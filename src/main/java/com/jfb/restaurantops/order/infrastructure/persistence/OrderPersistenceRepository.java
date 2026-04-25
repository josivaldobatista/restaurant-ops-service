package com.jfb.restaurantops.order.infrastructure.persistence;

import com.jfb.restaurantops.order.domain.enums.OrderStatus;
import com.jfb.restaurantops.order.domain.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

interface OrderPersistenceRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatus(OrderStatus status);
}