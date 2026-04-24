package com.jfb.restaurantops.order.domain.model;

import com.jfb.restaurantops.common.exception.BusinessException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "order_items")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "product_name", nullable = false, length = 120)
    private String productName;

    @Column(name = "unit_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "total_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    private OrderItem(
            Order order,
            Long productId,
            String productName,
            BigDecimal unitPrice,
            Integer quantity
    ) {
        validateOrder(order);
        validateProduct(productId, productName);
        validateUnitPrice(unitPrice);
        validateQuantity(quantity);

        this.order = order;
        this.productId = productId;
        this.productName = productName.trim();
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.totalPrice = calculateTotalPrice(unitPrice, quantity);
    }

    static OrderItem create(
            Order order,
            Long productId,
            String productName,
            BigDecimal unitPrice,
            Integer quantity
    ) {
        return new OrderItem(order, productId, productName, unitPrice, quantity);
    }

    private BigDecimal calculateTotalPrice(BigDecimal unitPrice, Integer quantity) {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    private void validateOrder(Order order) {
        if (order == null) {
            throw new BusinessException("Order is required.");
        }
    }

    private void validateProduct(Long productId, String productName) {
        if (productId == null) {
            throw new BusinessException("Product id is required.");
        }

        if (productName == null || productName.isBlank()) {
            throw new BusinessException("Product name is required.");
        }
    }

    private void validateUnitPrice(BigDecimal unitPrice) {
        if (unitPrice == null) {
            throw new BusinessException("Unit price is required.");
        }

        if (unitPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Unit price must be greater than zero.");
        }
    }

    private void validateQuantity(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new BusinessException("Quantity must be greater than zero.");
        }
    }
}