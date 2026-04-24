package com.jfb.restaurantops.order.api.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AddItemToOrderRequest(

        @NotNull(message = "Product id is required.")
        Long productId,

        @NotNull(message = "Quantity is required.")
        @Min(value = 1, message = "Quantity must be greater than zero.")
        Integer quantity
) {
}