package com.jfb.restaurantops.product.domain;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.test.TestDataFactory;
import com.jfb.restaurantops.product.domain.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

class ProductTest {

    private static final Long COMPANY_ID = 1L;

    @Test
    void shouldCreateActiveProduct() {
        Product product = TestDataFactory.product();

        assertThat(product.getName()).isEqualTo("X-Burger");
        assertThat(product.getDescription()).isEqualTo("Hambúrguer artesanal");
        assertThat(product.getPrice()).isEqualByComparingTo(BigDecimal.valueOf(29.90));
        assertThat(product.isActive()).isTrue();
    }

    @Test
    void shouldTrimNameAndDescriptionWhenCreatingProduct() {
        Product product = TestDataFactory.product();

        assertThat(product.getName()).isEqualTo("X-Burger");
        assertThat(product.getDescription()).isEqualTo("Hambúrguer artesanal");
    }

    @Test
    void shouldSetDescriptionAsNullWhenBlank() {
        Product product = Product.create(
                COMPANY_ID,
                "X-Burger",
                "   ",
                BigDecimal.valueOf(29.90)
        );

        assertThat(product.getDescription()).isNull();
    }

    @Test
    void shouldNotCreateProductWithBlankName() {
        assertThatThrownBy(() -> Product.create(
                COMPANY_ID,
                " ",
                "Descrição",
                BigDecimal.valueOf(29.90)
        ))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Product name is required.");
    }

    @Test
    void shouldNotCreateProductWithNullPrice() {
        assertThatThrownBy(() -> Product.create(
                COMPANY_ID,
                "X-Burger",
                "Descrição",
                null
        ))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Product price is required.");
    }

    @Test
    void shouldNotCreateProductWithZeroPrice() {
        assertThatThrownBy(() -> Product.create(
                COMPANY_ID,
                "X-Burger",
                "Descrição",
                BigDecimal.ZERO
        ))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Product price must be greater than zero.");
    }

    @Test
    void shouldUpdateProduct() {
        Product product = Product.create(
                COMPANY_ID,
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        product.update(
                "X-Bacon",
                "Hambúrguer com bacon",
                BigDecimal.valueOf(34.90)
        );

        assertThat(product.getName()).isEqualTo("X-Bacon");
        assertThat(product.getDescription()).isEqualTo("Hambúrguer com bacon");
        assertThat(product.getPrice()).isEqualByComparingTo(BigDecimal.valueOf(34.90));
    }

    @Test
    void shouldDeactivateProduct() {
        Product product = Product.create(
                COMPANY_ID,
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        product.deactivate();

        assertThat(product.isActive()).isFalse();
    }

    @Test
    void shouldNotUpdateInactiveProduct() {
        Product product = Product.create(
                COMPANY_ID,
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        product.deactivate();

        assertThatThrownBy(() -> product.update(
                "X-Bacon",
                "Hambúrguer com bacon",
                BigDecimal.valueOf(34.90)
        ))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Product is inactive and cannot be changed.");
    }
}