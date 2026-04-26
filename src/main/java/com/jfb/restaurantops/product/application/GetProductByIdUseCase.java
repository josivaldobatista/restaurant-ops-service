package com.jfb.restaurantops.product.application;

import com.jfb.restaurantops.auth.application.AuthenticatedUserService;
import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.product.api.response.ProductResponse;
import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import com.jfb.restaurantops.product.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetProductByIdUseCase {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final AuthenticatedUserService authenticatedUserService;

    @Transactional(readOnly = true)
    public ProductResponse execute(Long id) {
        Long companyId = authenticatedUserService.getCompanyId();

        Product product = productRepository.findByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found."));

        return productMapper.toResponse(product);
    }
}