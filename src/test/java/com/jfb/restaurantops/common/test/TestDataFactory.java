package com.jfb.restaurantops.common.test;

import com.jfb.restaurantops.product.domain.model.Product;

import java.math.BigDecimal;

public class TestDataFactory {

    public static final Long COMPANY_ID = 1L;

    public static Product product() {
        return Product.create(
                COMPANY_ID,
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );
    }
}