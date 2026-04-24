package com.jfb.restaurantops.order.domain;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.order.domain.enums.OrderStatus;
import com.jfb.restaurantops.order.domain.model.Order;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

class OrderTest {

    @Test
    void shouldCreateOpenOrder() {
        Order order = Order.create(1L);

        assertThat(order.getServiceTableId()).isEqualTo(1L);
        assertThat(order.getStatus()).isEqualTo(OrderStatus.OPEN);
        assertThat(order.getTotalAmount()).isEqualByComparingTo(BigDecimal.ZERO);
        assertThat(order.getItems()).isEmpty();
    }

    @Test
    void shouldNotCreateOrderWithoutServiceTableId() {
        assertThatThrownBy(() -> Order.create(null))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Service table id is required.");
    }

    @Test
    void shouldAddItemToOpenOrder() {
        Order order = Order.create(1L);

        order.addItem(
                10L,
                "X-Burger",
                BigDecimal.valueOf(29.90),
                2
        );

        assertThat(order.getItems()).hasSize(1);
        assertThat(order.getTotalAmount()).isEqualByComparingTo(BigDecimal.valueOf(59.80));

        var item = order.getItems().getFirst();

        assertThat(item.getProductId()).isEqualTo(10L);
        assertThat(item.getProductName()).isEqualTo("X-Burger");
        assertThat(item.getUnitPrice()).isEqualByComparingTo(BigDecimal.valueOf(29.90));
        assertThat(item.getQuantity()).isEqualTo(2);
        assertThat(item.getTotalPrice()).isEqualByComparingTo(BigDecimal.valueOf(59.80));
    }

    @Test
    void shouldAddMultipleItemsAndRecalculateTotal() {
        Order order = Order.create(1L);

        order.addItem(10L, "X-Burger", BigDecimal.valueOf(29.90), 2);
        order.addItem(11L, "Batata Frita", BigDecimal.valueOf(14.50), 1);

        assertThat(order.getItems()).hasSize(2);
        assertThat(order.getTotalAmount()).isEqualByComparingTo(BigDecimal.valueOf(74.30));
    }

    @Test
    void shouldNotAddItemWhenOrderIsNotOpen() {
        Order order = Order.create(1L);

        order.addItem(10L, "X-Burger", BigDecimal.valueOf(29.90), 1);
        order.sendToPreparation();

        assertThatThrownBy(() -> order.addItem(
                11L,
                "Batata Frita",
                BigDecimal.valueOf(14.50),
                1
        ))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Only open orders can be changed.");
    }

    @Test
    void shouldNotAddItemWithoutProductId() {
        Order order = Order.create(1L);

        assertThatThrownBy(() -> order.addItem(
                null,
                "X-Burger",
                BigDecimal.valueOf(29.90),
                1
        ))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Product id is required.");
    }

    @Test
    void shouldNotAddItemWithoutProductName() {
        Order order = Order.create(1L);

        assertThatThrownBy(() -> order.addItem(
                10L,
                " ",
                BigDecimal.valueOf(29.90),
                1
        ))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Product name is required.");
    }

    @Test
    void shouldNotAddItemWithInvalidUnitPrice() {
        Order order = Order.create(1L);

        assertThatThrownBy(() -> order.addItem(
                10L,
                "X-Burger",
                BigDecimal.ZERO,
                1
        ))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Unit price must be greater than zero.");
    }

    @Test
    void shouldNotAddItemWithInvalidQuantity() {
        Order order = Order.create(1L);

        assertThatThrownBy(() -> order.addItem(
                10L,
                "X-Burger",
                BigDecimal.valueOf(29.90),
                0
        ))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Quantity must be greater than zero.");
    }

    @Test
    void shouldSendOpenOrderToPreparation() {
        Order order = Order.create(1L);
        order.addItem(10L, "X-Burger", BigDecimal.valueOf(29.90), 1);

        order.sendToPreparation();

        assertThat(order.getStatus()).isEqualTo(OrderStatus.IN_PREPARATION);
    }

    @Test
    void shouldNotSendOrderWithoutItemsToPreparation() {
        Order order = Order.create(1L);

        assertThatThrownBy(order::sendToPreparation)
                .isInstanceOf(BusinessException.class)
                .hasMessage("Order must have at least one item.");
    }

    @Test
    void shouldMarkOrderAsReady() {
        Order order = Order.create(1L);
        order.addItem(10L, "X-Burger", BigDecimal.valueOf(29.90), 1);
        order.sendToPreparation();

        order.markAsReady();

        assertThat(order.getStatus()).isEqualTo(OrderStatus.READY);
    }

    @Test
    void shouldNotMarkOpenOrderAsReady() {
        Order order = Order.create(1L);

        assertThatThrownBy(order::markAsReady)
                .isInstanceOf(BusinessException.class)
                .hasMessage("Only orders in preparation can be marked as ready.");
    }

    @Test
    void shouldFinishOrder() {
        Order order = Order.create(1L);
        order.addItem(10L, "X-Burger", BigDecimal.valueOf(29.90), 1);

        order.finish();

        assertThat(order.getStatus()).isEqualTo(OrderStatus.FINISHED);
    }

    @Test
    void shouldNotFinishOrderWithoutItems() {
        Order order = Order.create(1L);

        assertThatThrownBy(order::finish)
                .isInstanceOf(BusinessException.class)
                .hasMessage("Order must have at least one item.");
    }

    @Test
    void shouldCancelOrder() {
        Order order = Order.create(1L);

        order.cancel();

        assertThat(order.getStatus()).isEqualTo(OrderStatus.CANCELLED);
    }

    @Test
    void shouldNotCancelFinishedOrder() {
        Order order = Order.create(1L);
        order.addItem(10L, "X-Burger", BigDecimal.valueOf(29.90), 1);
        order.finish();

        assertThatThrownBy(order::cancel)
                .isInstanceOf(BusinessException.class)
                .hasMessage("Finished orders cannot be cancelled.");
    }

    @Test
    void shouldReturnUnmodifiableItemsList() {
        Order order = Order.create(1L);
        order.addItem(10L, "X-Burger", BigDecimal.valueOf(29.90), 1);

        assertThatThrownBy(() -> order.getItems().clear())
                .isInstanceOf(UnsupportedOperationException.class);
    }
}