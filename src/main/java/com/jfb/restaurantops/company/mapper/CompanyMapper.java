package com.jfb.restaurantops.company.mapper;

import com.jfb.restaurantops.company.api.response.CompanyResponse;
import com.jfb.restaurantops.company.domain.model.Company;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    CompanyResponse toResponse(Company company);
}