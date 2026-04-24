package com.jfb.restaurantops.order.application;

import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.order.api.response.OrderResponse;
import com.jfb.restaurantops.order.domain.enums.OrderStatus;
import com.jfb.restaurantops.order.domain.model.Order;
import com.jfb.restaurantops.order.domain.repository.OrderRepository;
import com.jfb.restaurantops.order.mapper.OrderMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SendOrderToPreparationUseCaseTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private SendOrderToPreparationUseCase useCase;

    @Test
    void shouldSendOrderToPreparation() {
        Long orderId = 1L;
        Order order = Order.create(1L);
        order.addItem(10L, "X-Burger", BigDecimal.valueOf(29.90), 1);

        OrderResponse expected = new OrderResponse(
                orderId,
                1L,
                OrderStatus.IN_PREPARATION,
                BigDecimal.valueOf(29.90),
                List.of(),
                Instant.now(),
                Instant.now()
        );

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));
        when(orderRepository.save(order)).thenReturn(order);
        when(orderMapper.toResponse(order)).thenReturn(expected);

        OrderResponse response = useCase.execute(orderId);

        assertThat(response).isEqualTo(expected);
        assertThat(order.getStatus()).isEqualTo(OrderStatus.IN_PREPARATION);

        verify(orderRepository).findById(orderId);
        verify(orderRepository).save(order);
        verify(orderMapper).toResponse(order);
    }

    @Test
    void shouldNotSendOrderToPreparationWhenNotFound() {
        Long orderId = 99L;

        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(orderId))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Order not found.");

        verify(orderRepository).findById(orderId);
        verify(orderRepository, never()).save(any());
        verifyNoInteractions(orderMapper);
    }
}