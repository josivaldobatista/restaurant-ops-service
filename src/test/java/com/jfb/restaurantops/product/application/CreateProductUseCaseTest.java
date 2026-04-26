package com.jfb.restaurantops.product.application;

import com.jfb.restaurantops.auth.application.AuthenticatedUserService;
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

    @Mock
    private AuthenticatedUserService authenticatedUserService;

    @InjectMocks
    private CreateProductUseCase createProductUseCase;

    @Test
    void shouldCreateProduct() {
        Long companyId = 1L;

        CreateProductRequest request = new CreateProductRequest(
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        Product savedProduct = Product.create(
                companyId,
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        ProductResponse expectedResponse = new ProductResponse(
                1L,
                "X-Burger",
                companyId,
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90),
                true,
                Instant.now(),
                Instant.now()
        );

        when(authenticatedUserService.getCompanyId()).thenReturn(companyId);
        when(productRepository.existsByNameIgnoreCaseAndCompanyId("X-Burger", companyId)).thenReturn(false);
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);
        when(productMapper.toResponse(savedProduct)).thenReturn(expectedResponse);

        ProductResponse response = createProductUseCase.execute(request);

        assertThat(response).isEqualTo(expectedResponse);

        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        verify(productRepository).save(productCaptor.capture());

        Product capturedProduct = productCaptor.getValue();

        assertThat(capturedProduct.getCompanyId()).isEqualTo(companyId);
        assertThat(capturedProduct.getName()).isEqualTo("X-Burger");
        assertThat(capturedProduct.getDescription()).isEqualTo("Hambúrguer artesanal");
        assertThat(capturedProduct.getPrice()).isEqualByComparingTo(BigDecimal.valueOf(29.90));
        assertThat(capturedProduct.isActive()).isTrue();

        verify(authenticatedUserService).getCompanyId();
        verify(productRepository).existsByNameIgnoreCaseAndCompanyId("X-Burger", companyId);
        verify(productMapper).toResponse(savedProduct);
    }

    @Test
    void shouldNotCreateProductWhenNameAlreadyExistsForCompany() {
        Long companyId = 1L;

        CreateProductRequest request = new CreateProductRequest(
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        when(authenticatedUserService.getCompanyId()).thenReturn(companyId);
        when(productRepository.existsByNameIgnoreCaseAndCompanyId("X-Burger", companyId)).thenReturn(true);

        assertThatThrownBy(() -> createProductUseCase.execute(request))
                .isInstanceOf(BusinessException.class)
                .hasMessage("A product with this name already exists for this company.");

        verify(authenticatedUserService).getCompanyId();
        verify(productRepository).existsByNameIgnoreCaseAndCompanyId("X-Burger", companyId);
        verify(productRepository, never()).save(any());
        verifyNoInteractions(productMapper);
    }
}