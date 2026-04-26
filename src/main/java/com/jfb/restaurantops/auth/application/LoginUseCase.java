package com.jfb.restaurantops.auth.application;

import com.jfb.restaurantops.auth.api.request.LoginRequest;
import com.jfb.restaurantops.auth.api.response.AuthResponse;
import com.jfb.restaurantops.auth.infrastructure.security.JwtService;
import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.user.domain.model.User;
import com.jfb.restaurantops.user.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponse execute(LoginRequest request) {
        User user = userRepository.findByEmail(request.email().trim().toLowerCase())
                .orElseThrow(() -> new BusinessException("Invalid credentials."));

        if (!user.isActive()) {
            throw new BusinessException("User is inactive.");
        }

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BusinessException("Invalid credentials.");
        }

        String token = jwtService.generateToken(user);

        return new AuthResponse(
                token,
                "Bearer",
                user.getId(),
                user.getCompanyId(),
                user.getName(),
                user.getEmail(),
                user.getRole().name()
        );
    }
}