package com.jfb.restaurantops.company.domain.repository;

import com.jfb.restaurantops.company.domain.model.Company;

import java.util.Optional;

public interface CompanyRepository {

    Company save(Company company);

    Optional<Company> findById(Long id);

    boolean existsByDocument(String document);
}