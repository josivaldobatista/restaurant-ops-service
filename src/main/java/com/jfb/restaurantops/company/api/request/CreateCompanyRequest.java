package com.jfb.restaurantops.company.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCompanyRequest(

        @NotBlank(message = "Company name is required.")
        @Size(max = 150, message = "Company name must have at most 150 characters.")
        String name,

        @NotBlank(message = "Company document is required.")
        @Size(max = 20, message = "Company document must have at most 20 characters.")
        String document
) {
}