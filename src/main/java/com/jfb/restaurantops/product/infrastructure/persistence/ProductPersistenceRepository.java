package com.jfb.restaurantops.product.infrastructure.persistence;

import com.jfb.restaurantops.product.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductPersistenceRepository extends JpaRepository<Product, Long> {

    boolean existsByNameIgnoreCase(String name);
}