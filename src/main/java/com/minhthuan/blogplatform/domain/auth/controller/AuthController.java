package com.minhthuan.blogplatform.domain.auth.controller;

import com.minhthuan.blogplatform.domain.auth.dto.login_dto.LoginRequest;
import com.minhthuan.blogplatform.domain.auth.dto.login_dto.LoginResponse;
import com.minhthuan.blogplatform.domain.auth.dto.refresh_dto.RefreshRequest;
import com.minhthuan.blogplatform.domain.auth.dto.refresh_dto.RefreshResponse;
import com.minhthuan.blogplatform.domain.auth.dto.register_dto.RegisterRequest;
import com.minhthuan.blogplatform.domain.auth.dto.register_dto.RegisterResponse;
import com.minhthuan.blogplatform.domain.auth.service.AuthService;
import com.minhthuan.blogplatform.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Endpoints for user registration and login")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<RegisterResponse>> register(@RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(authService.register(registerRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<RefreshResponse>> refresh(@RequestBody RefreshRequest refreshRequest) {
        return ResponseEntity.ok(authService.refresh(refreshRequest));
    }
}
