package com.jfb.restaurantops.order.infrastructure.persistence;

import com.jfb.restaurantops.order.domain.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

interface OrderPersistenceRepository extends JpaRepository<Order, Long> {
}