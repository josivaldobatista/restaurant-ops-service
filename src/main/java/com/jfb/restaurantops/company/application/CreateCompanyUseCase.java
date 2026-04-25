package com.jfb.restaurantops.company.application;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.company.api.request.CreateCompanyRequest;
import com.jfb.restaurantops.company.api.response.CompanyResponse;
import com.jfb.restaurantops.company.domain.model.Company;
import com.jfb.restaurantops.company.domain.repository.CompanyRepository;
import com.jfb.restaurantops.company.mapper.CompanyMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateCompanyUseCase {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    @Transactional
    public CompanyResponse execute(CreateCompanyRequest request) {
        if (companyRepository.existsByDocument(request.document())) {
            throw new BusinessException("A company with this document already exists.");
        }

        Company company = Company.createTrial(
                request.name(),
                request.document()
        );

        Company savedCompany = companyRepository.save(company);
        return companyMapper.toResponse(savedCompany);
    }
}