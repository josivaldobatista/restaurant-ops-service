package com.jfb.restaurantops.order.mapper;

import com.jfb.restaurantops.order.api.response.OrderItemResponse;
import com.jfb.restaurantops.order.api.response.OrderResponse;
import com.jfb.restaurantops.order.domain.model.Order;
import com.jfb.restaurantops.order.domain.model.OrderItem;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponse toResponse(Order order);

    OrderItemResponse toItemResponse(OrderItem item);
}