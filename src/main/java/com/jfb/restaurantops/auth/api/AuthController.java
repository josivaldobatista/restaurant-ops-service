package com.jfb.restaurantops.auth.api;

import com.jfb.restaurantops.auth.api.request.LoginRequest;
import com.jfb.restaurantops.auth.api.response.AuthResponse;
import com.jfb.restaurantops.auth.application.LoginUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final LoginUseCase loginUseCase;

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return loginUseCase.execute(request);
    }
}