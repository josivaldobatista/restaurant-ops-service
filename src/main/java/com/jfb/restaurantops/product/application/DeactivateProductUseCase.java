package com.jfb.restaurantops.product.application;

import com.jfb.restaurantops.auth.application.AuthenticatedUserService;
import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeactivateProductUseCase {

    private final ProductRepository productRepository;
    private final AuthenticatedUserService authenticatedUserService;

    @Transactional
    public void execute(Long id) {
        Long companyId = authenticatedUserService.getCompanyId();

        Product product = productRepository.findByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found."));

        product.deactivate();
        productRepository.save(product);
    }
}