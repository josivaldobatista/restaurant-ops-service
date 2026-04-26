package com.jfb.restaurantops.product.application;

import com.jfb.restaurantops.auth.application.AuthenticatedUserService;
import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.product.api.request.UpdateProductRequest;
import com.jfb.restaurantops.product.api.response.ProductResponse;
import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import com.jfb.restaurantops.product.mapper.ProductMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateProductUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @Mock
    private AuthenticatedUserService authenticatedUserService;

    @InjectMocks
    private UpdateProductUseCase updateProductUseCase;

    @Test
    void shouldUpdateProduct() {
        Long companyId = 1L;
        Long productId = 1L;

        Product product = Product.create(
                companyId,
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        UpdateProductRequest request = new UpdateProductRequest(
                "X-Bacon",
                "Hambúrguer com bacon",
                BigDecimal.valueOf(34.90)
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
        when(productRepository.findByIdAndCompanyId(productId, companyId)).thenReturn(Optional.of(product));
        when(productRepository.existsByNameIgnoreCaseAndCompanyId("X-Bacon", companyId)).thenReturn(false);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.toResponse(product)).thenReturn(expectedResponse);

        ProductResponse response = updateProductUseCase.execute(productId, request);

        assertThat(response).isEqualTo(expectedResponse);
        assertThat(product.getName()).isEqualTo("X-Bacon");
        assertThat(product.getDescription()).isEqualTo("Hambúrguer com bacon");
        assertThat(product.getPrice()).isEqualByComparingTo(BigDecimal.valueOf(34.90));

        verify(authenticatedUserService).getCompanyId();
        verify(productRepository).findByIdAndCompanyId(productId, companyId);
        verify(productRepository).existsByNameIgnoreCaseAndCompanyId("X-Bacon", companyId);
        verify(productRepository).save(product);
        verify(productMapper).toResponse(product);
    }

    @Test
    void shouldUpdateProductKeepingSameName() {
        Long companyId = 1L;
        Long productId = 1L;

        Product product = Product.create(
                companyId,
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        UpdateProductRequest request = new UpdateProductRequest(
                "X-Burger",
                "Nova descrição",
                BigDecimal.valueOf(31.90)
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
        when(productRepository.findByIdAndCompanyId(productId, companyId)).thenReturn(Optional.of(product));
        when(productRepository.existsByNameIgnoreCaseAndCompanyId("X-Burger", companyId)).thenReturn(true);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.toResponse(product)).thenReturn(expectedResponse);

        ProductResponse response = updateProductUseCase.execute(productId, request);

        assertThat(response).isEqualTo(expectedResponse);
        assertThat(product.getName()).isEqualTo("X-Burger");
        assertThat(product.getDescription()).isEqualTo("Nova descrição");
        assertThat(product.getPrice()).isEqualByComparingTo(BigDecimal.valueOf(31.90));

        verify(authenticatedUserService).getCompanyId();
        verify(productRepository).findByIdAndCompanyId(productId, companyId);
        verify(productRepository).existsByNameIgnoreCaseAndCompanyId("X-Burger", companyId);
        verify(productRepository).save(product);
        verify(productMapper).toResponse(product);
    }

    @Test
    void shouldNotUpdateProductWhenProductDoesNotExistForCompany() {
        Long companyId = 1L;
        Long productId = 99L;

        UpdateProductRequest request = new UpdateProductRequest(
                "X-Bacon",
                "Hambúrguer com bacon",
                BigDecimal.valueOf(34.90)
        );

        when(authenticatedUserService.getCompanyId()).thenReturn(companyId);
        when(productRepository.findByIdAndCompanyId(productId, companyId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> updateProductUseCase.execute(productId, request))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Product not found.");

        verify(authenticatedUserService).getCompanyId();
        verify(productRepository).findByIdAndCompanyId(productId, companyId);
        verify(productRepository, never()).existsByNameIgnoreCaseAndCompanyId(anyString(), anyLong());
        verify(productRepository, never()).save(any());
        verifyNoInteractions(productMapper);
    }

    @Test
    void shouldNotUpdateProductWhenAnotherProductAlreadyUsesNameForCompany() {
        Long companyId = 1L;
        Long productId = 1L;

        Product product = Product.create(
                companyId,
                "X-Burger",
                "Hambúrguer artesanal",
                BigDecimal.valueOf(29.90)
        );

        UpdateProductRequest request = new UpdateProductRequest(
                "X-Bacon",
                "Hambúrguer com bacon",
                BigDecimal.valueOf(34.90)
        );

        when(authenticatedUserService.getCompanyId()).thenReturn(companyId);
        when(productRepository.findByIdAndCompanyId(productId, companyId)).thenReturn(Optional.of(product));
        when(productRepository.existsByNameIgnoreCaseAndCompanyId("X-Bacon", companyId)).thenReturn(true);

        assertThatThrownBy(() -> updateProductUseCase.execute(productId, request))
                .isInstanceOf(BusinessException.class)
                .hasMessage("A product with this name already exists for this company.");

        verify(authenticatedUserService).getCompanyId();
        verify(productRepository).findByIdAndCompanyId(productId, companyId);
        verify(productRepository).existsByNameIgnoreCaseAndCompanyId("X-Bacon", companyId);
        verify(productRepository, never()).save(any());
        verifyNoInteractions(productMapper);
    }
}