package com.jfb.restaurantops.table.api.response;

import com.jfb.restaurantops.table.domain.enums.ServiceTableStatus;

import java.time.Instant;

public record ServiceTableResponse(
        Long id,
        Integer number,
        Integer capacity,
        ServiceTableStatus status,
        Instant createdAt,
        Instant updatedAt
) {
}