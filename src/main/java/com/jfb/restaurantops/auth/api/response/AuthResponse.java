package com.jfb.restaurantops.auth.api.response;

public record AuthResponse(
        String accessToken,
        String tokenType,
        Long userId,
        Long companyId,
        String name,
        String email,
        String role
) {
}