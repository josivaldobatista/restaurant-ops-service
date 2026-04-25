package com.jfb.restaurantops.company.api.response;

import com.jfb.restaurantops.company.domain.enums.BillingType;
import com.jfb.restaurantops.company.domain.enums.CompanyStatus;
import com.jfb.restaurantops.company.domain.enums.SubscriptionPlan;

import java.time.Instant;

public record CompanyResponse(
        Long id,
        String name,
        String document,
        SubscriptionPlan plan,
        BillingType billingType,
        CompanyStatus status,
        Instant trialEndsAt,
        Instant subscriptionEndsAt,
        Instant createdAt,
        Instant updatedAt
) {
}