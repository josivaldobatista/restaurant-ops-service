package com.jfb.restaurantops.order.application;

import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.order.api.request.AddItemToOrderRequest;
import com.jfb.restaurantops.order.api.response.OrderResponse;
import com.jfb.restaurantops.order.domain.enums.OrderStatus;
import com.jfb.restaurantops.order.domain.model.Order;
import com.jfb.restaurantops.order.domain.repository.OrderRepository;
import com.jfb.restaurantops.order.mapper.OrderMapper;
import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AddItemToOrderUseCaseTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private AddItemToOrderUseCase addItemToOrderUseCase;

    @Test
    void shouldAddItemToOrder() {
        Long orderId = 1L;
        Long productId = 10L;

        Order order = Order.create(1L);

        Product product = Product.create(
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );
        setProductId(product, productId);

        AddItemToOrderRequest request = new AddItemToOrderRequest(productId, 2);

        OrderResponse expectedResponse = new OrderResponse(
                orderId,
                1L,
                OrderStatus.OPEN,
                BigDecimal.valueOf(59.80),
                List.of(),
                Instant.now(),
                Instant.now()
        );

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));
        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        when(orderRepository.save(order)).thenReturn(order);
        when(orderMapper.toResponse(order)).thenReturn(expectedResponse);

        OrderResponse response = addItemToOrderUseCase.execute(orderId, request);

        assertThat(response).isEqualTo(expectedResponse);
        assertThat(order.getItems()).hasSize(1);
        assertThat(order.getTotalAmount()).isEqualByComparingTo(BigDecimal.valueOf(59.80));

        var item = order.getItems().getFirst();

        assertThat(item.getProductId()).isEqualTo(productId);
        assertThat(item.getProductName()).isEqualTo("X-Burger");
        assertThat(item.getUnitPrice()).isEqualByComparingTo(BigDecimal.valueOf(29.90));
        assertThat(item.getQuantity()).isEqualTo(2);
        assertThat(item.getTotalPrice()).isEqualByComparingTo(BigDecimal.valueOf(59.80));

        verify(orderRepository).findById(orderId);
        verify(productRepository).findById(productId);
        verify(orderRepository).save(order);
        verify(orderMapper).toResponse(order);
    }

    private void setProductId(Product product, Long id) {
        ReflectionTestUtils.setField(product, "id", id);
    }

    @Test
    void shouldNotAddItemWhenOrderDoesNotExist() {
        Long orderId = 99L;

        AddItemToOrderRequest request = new AddItemToOrderRequest(10L, 2);

        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> addItemToOrderUseCase.execute(orderId, request))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Order not found.");

        verify(orderRepository).findById(orderId);
        verifyNoInteractions(productRepository);
        verify(orderRepository, never()).save(any());
        verifyNoInteractions(orderMapper);
    }

    @Test
    void shouldNotAddItemWhenProductDoesNotExist() {
        Long orderId = 1L;
        Long productId = 99L;

        Order order = Order.create(1L);

        AddItemToOrderRequest request = new AddItemToOrderRequest(productId, 2);

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));
        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> addItemToOrderUseCase.execute(orderId, request))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Product not found.");

        verify(orderRepository).findById(orderId);
        verify(productRepository).findById(productId);
        verify(orderRepository, never()).save(any());
        verifyNoInteractions(orderMapper);
    }
}