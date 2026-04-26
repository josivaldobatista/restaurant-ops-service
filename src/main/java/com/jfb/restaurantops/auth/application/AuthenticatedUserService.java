package com.jfb.restaurantops.auth.application;

import com.jfb.restaurantops.auth.infrastructure.security.AuthenticatedUser;
import com.jfb.restaurantops.common.exception.BusinessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticatedUserService {

    public AuthenticatedUser getCurrentUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (!(principal instanceof AuthenticatedUser authenticatedUser)) {
            throw new BusinessException("Authenticated user not found.");
        }

        return authenticatedUser;
    }

    public Long getCompanyId() {
        return getCurrentUser().companyId();
    }

    public Long getUserId() {
        return getCurrentUser().userId();
    }
}