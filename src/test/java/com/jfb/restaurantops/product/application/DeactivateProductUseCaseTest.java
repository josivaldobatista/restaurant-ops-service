package com.jfb.restaurantops.product.application;

import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeactivateProductUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private DeactivateProductUseCase deactivateProductUseCase;

    @Test
    void shouldDeactivateProduct() {
        Long productId = 1L;

        Product product = Product.create(
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        when(productRepository.save(product)).thenReturn(product);

        deactivateProductUseCase.execute(productId);

        assertThat(product.isActive()).isFalse();

        verify(productRepository).findById(productId);
        verify(productRepository).save(product);
    }

    @Test
    void shouldNotDeactivateProductWhenProductDoesNotExist() {
        Long productId = 99L;

        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> deactivateProductUseCase.execute(productId))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Product not found.");

        verify(productRepository).findById(productId);
        verify(productRepository, never()).save(any());
    }
}