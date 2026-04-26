package com.jfb.restaurantops.product.infrastructure.persistence;

import com.jfb.restaurantops.product.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductPersistenceRepository extends JpaRepository<Product, Long> {

    boolean existsByNameIgnoreCase(String name);

    List<Product> findAllByCompanyId(Long companyId);

    Optional<Product> findByIdAndCompanyId(Long id, Long companyId);

    boolean existsByNameIgnoreCaseAndCompanyId(String name, Long companyId);
}