package com.jfb.restaurantops.order.application;

import com.jfb.restaurantops.order.api.request.CreateOrderRequest;
import com.jfb.restaurantops.order.api.response.OrderResponse;
import com.jfb.restaurantops.order.domain.model.Order;
import com.jfb.restaurantops.order.domain.repository.OrderRepository;
import com.jfb.restaurantops.order.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateOrderUseCase {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Transactional
    public OrderResponse execute(CreateOrderRequest request) {

        Order order = Order.create(request.serviceTableId());

        Order savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder);
    }
}