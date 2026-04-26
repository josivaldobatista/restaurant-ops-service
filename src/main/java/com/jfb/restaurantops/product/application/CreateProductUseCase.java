package com.jfb.restaurantops.product.application;

import com.jfb.restaurantops.auth.application.AuthenticatedUserService;
import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.product.api.request.CreateProductRequest;
import com.jfb.restaurantops.product.api.response.ProductResponse;
import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import com.jfb.restaurantops.product.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateProductUseCase {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final AuthenticatedUserService authenticatedUserService;

    @Transactional
    public ProductResponse execute(CreateProductRequest request) {
        Long companyId = authenticatedUserService.getCompanyId();

        if (productRepository.existsByNameIgnoreCaseAndCompanyId(request.name(), companyId)) {
            throw new BusinessException("A product with this name already exists for this company.");
        }

        Product product = Product.create(
                companyId,
                request.name(),
                request.description(),
                request.price()
        );

        Product savedProduct = productRepository.save(product);
        return productMapper.toResponse(savedProduct);
    }
}