package com.jfb.restaurantops.company.domain.model;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.model.BaseEntity;
import com.jfb.restaurantops.company.domain.enums.BillingType;
import com.jfb.restaurantops.company.domain.enums.CompanyStatus;
import com.jfb.restaurantops.company.domain.enums.SubscriptionPlan;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Getter
@Entity
@Table(name = "companies")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Company extends BaseEntity {

    private static final long DEFAULT_TRIAL_DAYS = 30L;
    private static final long SECONDS_PER_DAY = 24L * 60 * 60;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 20, unique = true)
    private String document;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SubscriptionPlan plan;

    @Enumerated(EnumType.STRING)
    @Column(name = "billing_type", nullable = false, length = 20)
    private BillingType billingType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CompanyStatus status;

    @Column(name = "trial_ends_at")
    private Instant trialEndsAt;

    @Column(name = "subscription_ends_at")
    private Instant subscriptionEndsAt;

    private Company(String name, String document) {
        validateName(name);
        validateDocument(document);

        this.name = name.trim();
        this.document = normalizeDocument(document);
    }

    public static Company createTrial(String name, String document) {
        Company company = new Company(name, document);

        company.plan = SubscriptionPlan.PRO;
        company.billingType = BillingType.TRIAL;
        company.status = CompanyStatus.ACTIVE;
        company.trialEndsAt = Instant.now().plusSeconds(DEFAULT_TRIAL_DAYS * SECONDS_PER_DAY);
        company.subscriptionEndsAt = null;

        return company;
    }

    public static Company createFree(String name, String document) {
        Company company = new Company(name, document);

        company.plan = SubscriptionPlan.FREE;
        company.billingType = BillingType.PAID;
        company.status = CompanyStatus.ACTIVE;
        company.trialEndsAt = null;
        company.subscriptionEndsAt = null;

        return company;
    }

    public void activatePaidPlan(SubscriptionPlan plan, Instant subscriptionEndsAt) {
        validatePaidPlan(plan);
        validateSubscriptionEnd(subscriptionEndsAt);

        this.plan = plan;
        this.billingType = BillingType.PAID;
        this.status = CompanyStatus.ACTIVE;
        this.trialEndsAt = null;
        this.subscriptionEndsAt = subscriptionEndsAt;
    }

    public void activateGiftPlan(SubscriptionPlan plan, Instant subscriptionEndsAt) {
        validateGiftPlan(plan);
        validateSubscriptionEnd(subscriptionEndsAt);

        this.plan = plan;
        this.billingType = BillingType.GIFT;
        this.status = CompanyStatus.ACTIVE;
        this.trialEndsAt = null;
        this.subscriptionEndsAt = subscriptionEndsAt;
    }

    public void moveToFreePlan() {
        this.plan = SubscriptionPlan.FREE;
        this.billingType = BillingType.PAID;
        this.status = CompanyStatus.ACTIVE;
        this.trialEndsAt = null;
        this.subscriptionEndsAt = null;
    }

    public void suspend() {
        if (this.status == CompanyStatus.CANCELLED) {
            throw new BusinessException("Cancelled company cannot be suspended.");
        }

        this.status = CompanyStatus.SUSPENDED;
    }

    public void cancel() {
        this.status = CompanyStatus.CANCELLED;
    }

    public boolean isTrialExpired() {
        return billingType == BillingType.TRIAL
                && trialEndsAt != null
                && Instant.now().isAfter(trialEndsAt);
    }

    public boolean isSubscriptionExpired() {
        return (billingType == BillingType.PAID || billingType == BillingType.GIFT)
                && subscriptionEndsAt != null
                && Instant.now().isAfter(subscriptionEndsAt);
    }

    private void validatePaidPlan(SubscriptionPlan plan) {
        if (plan == null) {
            throw new BusinessException("Subscription plan is required.");
        }

        if (plan == SubscriptionPlan.FREE) {
            throw new BusinessException("Paid subscription cannot use free plan.");
        }
    }

    private void validateGiftPlan(SubscriptionPlan plan) {
        if (plan == null) {
            throw new BusinessException("Subscription plan is required.");
        }

        if (plan == SubscriptionPlan.FREE) {
            throw new BusinessException("Gift subscription cannot use free plan.");
        }
    }

    private void validateSubscriptionEnd(Instant subscriptionEndsAt) {
        if (subscriptionEndsAt == null) {
            throw new BusinessException("Subscription end date is required.");
        }

        if (!subscriptionEndsAt.isAfter(Instant.now())) {
            throw new BusinessException("Subscription end date must be in the future.");
        }
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new BusinessException("Company name is required.");
        }
    }

    private void validateDocument(String document) {
        if (document == null || document.isBlank()) {
            throw new BusinessException("Company document is required.");
        }
    }

    private String normalizeDocument(String document) {
        return document.trim().replaceAll("\\D", "");
    }
}