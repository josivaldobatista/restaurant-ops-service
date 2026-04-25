package com.jfb.restaurantops.company.api;

import com.jfb.restaurantops.company.api.request.CreateCompanyRequest;
import com.jfb.restaurantops.company.api.response.CompanyResponse;
import com.jfb.restaurantops.company.application.CreateCompanyUseCase;
import com.jfb.restaurantops.company.application.GetCompanyByIdUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CreateCompanyUseCase createCompanyUseCase;
    private final GetCompanyByIdUseCase getCompanyByIdUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompanyResponse create(@Valid @RequestBody CreateCompanyRequest request) {
        return createCompanyUseCase.execute(request);
    }

    @GetMapping("/{id}")
    public CompanyResponse getById(@PathVariable Long id) {
        return getCompanyByIdUseCase.execute(id);
    }
}