package com.jfb.restaurantops.order.api.request;

import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(

        @NotNull(message = "Service table id is required.")
        Long serviceTableId
) {
}