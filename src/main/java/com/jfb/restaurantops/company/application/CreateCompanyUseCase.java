package com.jfb.restaurantops.company.application;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.company.api.request.CreateCompanyRequest;
import com.jfb.restaurantops.company.api.response.CompanyResponse;
import com.jfb.restaurantops.company.domain.model.Company;
import com.jfb.restaurantops.company.domain.repository.CompanyRepository;
import com.jfb.restaurantops.company.mapper.CompanyMapper;
import com.jfb.restaurantops.user.domain.enums.Role;
import com.jfb.restaurantops.user.domain.model.User;
import com.jfb.restaurantops.user.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateCompanyUseCase {

    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CompanyMapper companyMapper;

    @Transactional
    public CompanyResponse execute(CreateCompanyRequest request) {
        String normalizedEmail = request.adminEmail().trim().toLowerCase();

        if (companyRepository.existsByDocument(request.document())) {
            throw new BusinessException("A company with this document already exists.");
        }

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new BusinessException("A user with this email already exists.");
        }

        Company company = Company.createTrial(
                request.name(),
                request.document()
        );

        Company savedCompany = companyRepository.save(company);

        User adminUser = User.create(
                savedCompany.getId(),
                request.adminName(),
                normalizedEmail,
                passwordEncoder.encode(request.adminPassword()),
                Role.ADMIN
        );

        userRepository.save(adminUser);

        return companyMapper.toResponse(savedCompany);
    }
}