package com.jfb.restaurantops.table.api.request;

import com.jfb.restaurantops.table.domain.enums.ServiceTableStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateServiceTableStatusRequest(

        @NotNull(message = "Status is required.")
        ServiceTableStatus status
) {
}