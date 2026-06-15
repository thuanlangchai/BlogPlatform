package com.minhthuan.blogplatform.domain.auth.controller;

import com.minhthuan.blogplatform.domain.auth.dto.RegisterRequest;
import com.minhthuan.blogplatform.domain.auth.dto.RegisterResponse;
import com.minhthuan.blogplatform.domain.auth.service.AuthService;
import com.minhthuan.blogplatform.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<RegisterResponse>> register(@RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(authService.register(registerRequest));
    }
}
