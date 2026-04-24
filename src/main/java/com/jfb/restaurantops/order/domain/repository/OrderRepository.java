package com.jfb.restaurantops.order.domain.repository;

import com.jfb.restaurantops.order.domain.model.Order;

import java.util.Optional;

public interface OrderRepository {

    Order save(Order order);

    Optional<Order> findById(Long id);
}