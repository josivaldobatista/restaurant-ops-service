package com.jfb.restaurantops.order.domain.repository;

import com.jfb.restaurantops.order.domain.enums.OrderStatus;
import com.jfb.restaurantops.order.domain.model.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {

    Order save(Order order);

    Optional<Order> findById(Long id);

    List<Order> findByStatus(OrderStatus status);
}