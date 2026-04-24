package com.jfb.restaurantops.order.domain.model;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.model.BaseEntity;
import com.jfb.restaurantops.order.domain.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
@Entity
@Table(name = "orders")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "service_table_id", nullable = false)
    private Long serviceTableId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private OrderStatus status;

    @Column(name = "total_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<OrderItem> items = new ArrayList<>();

    private Order(Long serviceTableId) {
        validateServiceTable(serviceTableId);

        this.serviceTableId = serviceTableId;
        this.status = OrderStatus.OPEN;
        this.totalAmount = BigDecimal.ZERO;
    }

    public static Order create(Long serviceTableId) {
        return new Order(serviceTableId);
    }

    public void addItem(Long productId, String productName, BigDecimal unitPrice, Integer quantity) {
        validateCanBeChanged();

        OrderItem item = OrderItem.create(
                this,
                productId,
                productName,
                unitPrice,
                quantity
        );

        this.items.add(item);
        recalculateTotalAmount();
    }

    public void sendToPreparation() {
        validateStatus(OrderStatus.OPEN, "Only open orders can be sent to preparation.");
        validateHasItems();

        this.status = OrderStatus.IN_PREPARATION;
    }

    public void markAsReady() {
        validateStatus(OrderStatus.IN_PREPARATION, "Only orders in preparation can be marked as ready.");

        this.status = OrderStatus.READY;
    }

    public void finish() {
        if (this.status == OrderStatus.CANCELLED) {
            throw new BusinessException("Cancelled orders cannot be finished.");
        }

        if (this.status == OrderStatus.FINISHED) {
            throw new BusinessException("Order is already finished.");
        }

        validateHasItems();
        this.status = OrderStatus.FINISHED;
    }

    public void cancel() {
        if (this.status == OrderStatus.FINISHED) {
            throw new BusinessException("Finished orders cannot be cancelled.");
        }

        if (this.status == OrderStatus.CANCELLED) {
            throw new BusinessException("Order is already cancelled.");
        }

        this.status = OrderStatus.CANCELLED;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    private void recalculateTotalAmount() {
        this.totalAmount = this.items.stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private void validateCanBeChanged() {
        if (this.status != OrderStatus.OPEN) {
            throw new BusinessException("Only open orders can be changed.");
        }
    }

    private void validateHasItems() {
        if (this.items.isEmpty()) {
            throw new BusinessException("Order must have at least one item.");
        }
    }

    private void validateStatus(OrderStatus expectedStatus, String message) {
        if (this.status != expectedStatus) {
            throw new BusinessException(message);
        }
    }

    private void validateServiceTable(Long serviceTableId) {
        if (serviceTableId == null) {
            throw new BusinessException("Service table id is required.");
        }
    }
}