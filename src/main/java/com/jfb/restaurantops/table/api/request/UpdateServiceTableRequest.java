package com.jfb.restaurantops.table.api.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UpdateServiceTableRequest(

        @NotNull(message = "Number is required.")
        @Min(value = 1, message = "Number must be greater than zero.")
        Integer number,

        @NotNull(message = "Capacity is required.")
        @Min(value = 1, message = "Capacity must be greater than zero.")
        Integer capacity
) {
}