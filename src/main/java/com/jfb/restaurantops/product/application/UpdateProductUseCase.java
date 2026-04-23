package com.jfb.restaurantops.product.application;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.product.api.request.UpdateProductRequest;
import com.jfb.restaurantops.product.api.response.ProductResponse;
import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import com.jfb.restaurantops.product.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateProductUseCase {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional
    public ProductResponse execute(Long id, UpdateProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found."));

        boolean anotherProductAlreadyUsesName = productRepository.existsByNameIgnoreCase(request.name())
                && !product.getName().equalsIgnoreCase(request.name().trim());

        if (anotherProductAlreadyUsesName) {
            throw new BusinessException("A product with this name already exists.");
        }

        product.update(
                request.name(),
                request.description(),
                request.price()
        );

        Product updatedProduct = productRepository.save(product);
        return productMapper.toResponse(updatedProduct);
    }
}