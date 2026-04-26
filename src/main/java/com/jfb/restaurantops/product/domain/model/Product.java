package com.jfb.restaurantops.product.domain.model;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Entity
@Table(name = "products")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "company_id", nullable = false)
    private Long companyId;

    private Product(String name, String description, BigDecimal price, Long companyId) {
        validateCompanyId(companyId);
        validateName(name);
        validatePrice(price);

        this.companyId = companyId;
        this.name = normalizeName(name);
        this.description = normalizeDescription(description);
        this.price = price;
        this.active = true;
    }

    public static Product create(
            Long companyId,
            String name,
            String description,
            BigDecimal price
    ) {
        return new Product(name, description, price, companyId);
    }

    private void validateCompanyId(Long companyId) {
        if (companyId == null) {
            throw new BusinessException("Company id is required.");
        }
    }

    public void update(String name, String description, BigDecimal price) {
        validateName(name);
        validatePrice(price);
        validateActive();

        this.name = normalizeName(name);
        this.description = normalizeDescription(description);
        this.price = price;
    }

    public void deactivate() {
        validateActive();
        this.active = false;
    }

    private void validateActive() {
        if (!this.active) {
            throw new BusinessException("Product is inactive and cannot be changed.");
        }
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new BusinessException("Product name is required.");
        }
    }

    private void validatePrice(BigDecimal price) {
        if (price == null) {
            throw new BusinessException("Product price is required.");
        }

        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Product price must be greater than zero.");
        }
    }

    private String normalizeName(String value) {
        return value.trim();
    }

    private String normalizeDescription(String value) {
        if (Objects.isNull(value) || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}