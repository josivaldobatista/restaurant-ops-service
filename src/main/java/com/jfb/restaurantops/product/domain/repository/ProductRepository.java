package com.jfb.restaurantops.product.domain.repository;

import com.jfb.restaurantops.product.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Product save(Product product);

    Optional<Product> findById(Long id);

    List<Product> findAll();

    boolean existsByNameIgnoreCase(String name);
}