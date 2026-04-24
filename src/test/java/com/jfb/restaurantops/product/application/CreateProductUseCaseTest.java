package com.jfb.restaurantops.product.application;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.product.api.request.CreateProductRequest;
import com.jfb.restaurantops.product.api.response.ProductResponse;
import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import com.jfb.restaurantops.product.mapper.ProductMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateProductUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private CreateProductUseCase createProductUseCase;

    @Test
    void shouldCreateProduct() {
        CreateProductRequest request = new CreateProductRequest(
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        Product savedProduct = Product.create(
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        ProductResponse expectedResponse = new ProductResponse(
                1L,
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90),
                true,
                Instant.now(),
                Instant.now()
        );

        when(productRepository.existsByNameIgnoreCase("X-Burger")).thenReturn(false);
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);
        when(productMapper.toResponse(savedProduct)).thenReturn(expectedResponse);

        ProductResponse response = createProductUseCase.execute(request);

        assertThat(response).isEqualTo(expectedResponse);

        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        verify(productRepository).save(productCaptor.capture());

        Product capturedProduct = productCaptor.getValue();

        assertThat(capturedProduct.getName()).isEqualTo("X-Burger");
        assertThat(capturedProduct.getDescription()).isEqualTo("Hambúrguer artesanal");
        assertThat(capturedProduct.getPrice()).isEqualByComparingTo(BigDecimal.valueOf(29.90));
        assertThat(capturedProduct.isActive()).isTrue();

        verify(productRepository).existsByNameIgnoreCase("X-Burger");
        verify(productMapper).toResponse(savedProduct);
    }

    @Test
    void shouldNotCreateProductWhenNameAlreadyExists() {
        CreateProductRequest request = new CreateProductRequest(
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        when(productRepository.existsByNameIgnoreCase("X-Burger")).thenReturn(true);

        assertThatThrownBy(() -> createProductUseCase.execute(request))
                .isInstanceOf(BusinessException.class)
                .hasMessage("A product with this name already exists.");

        verify(productRepository).existsByNameIgnoreCase("X-Burger");
        verify(productRepository, never()).save(any());
        verifyNoInteractions(productMapper);
    }
}