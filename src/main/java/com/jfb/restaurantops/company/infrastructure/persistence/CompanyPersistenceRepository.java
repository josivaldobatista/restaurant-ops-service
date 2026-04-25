package com.jfb.restaurantops.company.infrastructure.persistence;

import com.jfb.restaurantops.company.domain.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

interface CompanyPersistenceRepository extends JpaRepository<Company, Long> {

    boolean existsByDocument(String document);
}