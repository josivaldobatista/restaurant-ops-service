package com.jfb.restaurantops.order.application;

import com.jfb.restaurantops.order.api.request.CreateOrderRequest;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateOrderUseCaseTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private CreateOrderUseCase createOrderUseCase;

    @Test
    void shouldCreateOrder() {
        CreateOrderRequest request = new CreateOrderRequest(1L);

        Order order = Order.create(1L);

        OrderResponse expected = new OrderResponse(
                1L,
                1L,
                OrderStatus.OPEN,
                BigDecimal.ZERO,
                null,
                Instant.now(),
                Instant.now()
        );

        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(orderMapper.toResponse(order)).thenReturn(expected);

        OrderResponse response = createOrderUseCase.execute(request);

        assertThat(response).isEqualTo(expected);

        verify(orderRepository).save(any(Order.class));
        verify(orderMapper).toResponse(order);
    }
}