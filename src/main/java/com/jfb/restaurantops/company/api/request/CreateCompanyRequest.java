package com.jfb.restaurantops.company.api.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCompanyRequest(

        @NotBlank(message = "Company name is required.")
        @Size(max = 150, message = "Company name must have at most 150 characters.")
        String name,

        @NotBlank(message = "Company document is required.")
        @Size(max = 20, message = "Company document must have at most 20 characters.")
        String document,

        @NotBlank(message = "Admin name is required.")
        @Size(max = 120, message = "Admin name must have at most 120 characters.")
        String adminName,

        @NotBlank(message = "Admin email is required.")
        @Email(message = "Admin email must be valid.")
        @Size(max = 150, message = "Admin email must have at most 150 characters.")
        String adminEmail,

        @NotBlank(message = "Admin password is required.")
        @Size(min = 8, max = 72, message = "Admin password must have between 8 and 72 characters.")
        String adminPassword
) {
}