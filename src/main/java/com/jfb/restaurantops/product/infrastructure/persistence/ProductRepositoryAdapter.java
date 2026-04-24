package com.jfb.restaurantops.product.infrastructure.persistence;

import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepository {

    private final ProductPersistenceRepository productPersistenceRepository;

    @Override
    public Product save(Product product) {
        return productPersistenceRepository.save(product);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productPersistenceRepository.findById(id);
    }

    @Override
    public List<Product> findAll() {
        return productPersistenceRepository.findAll();
    }

    @Override
    public boolean existsByNameIgnoreCase(String name) {
        return productPersistenceRepository.existsByNameIgnoreCase(name);
    }
}