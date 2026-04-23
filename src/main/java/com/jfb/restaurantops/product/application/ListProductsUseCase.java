package com.jfb.restaurantops.product.application;

import com.jfb.restaurantops.product.api.response.ProductResponse;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import com.jfb.restaurantops.product.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListProductsUseCase {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public List<ProductResponse> execute() {
        return productMapper.toResponseList(productRepository.findAll());
    }
}