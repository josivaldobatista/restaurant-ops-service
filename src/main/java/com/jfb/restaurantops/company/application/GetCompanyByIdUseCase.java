package com.jfb.restaurantops.company.application;

import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.company.api.response.CompanyResponse;
import com.jfb.restaurantops.company.domain.model.Company;
import com.jfb.restaurantops.company.domain.repository.CompanyRepository;
import com.jfb.restaurantops.company.mapper.CompanyMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetCompanyByIdUseCase {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    @Transactional(readOnly = true)
    public CompanyResponse execute(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found."));

        return companyMapper.toResponse(company);
    }
}