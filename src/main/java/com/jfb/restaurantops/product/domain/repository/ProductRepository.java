package com.jfb.restaurantops.product.domain.repository;

import com.jfb.restaurantops.product.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Product save(Product product);

    Optional<Product> findByIdAndCompanyId(Long id, Long companyId);

    List<Product> findAllByCompanyId(Long companyId);

    boolean existsByNameIgnoreCaseAndCompanyId(String name, Long companyId);
}