package com.minhthuan.blogplatform.domain.auth.service;

import com.minhthuan.blogplatform.domain.auth.dto.LoginRequest;
import com.minhthuan.blogplatform.domain.auth.dto.LoginResponse;
import com.minhthuan.blogplatform.domain.auth.dto.RegisterRequest;
import com.minhthuan.blogplatform.domain.auth.dto.RegisterResponse;
import com.minhthuan.blogplatform.response.ApiResponse;

public interface AuthService {
    ApiResponse<RegisterResponse> register(RegisterRequest registerRequest);
    ApiResponse<LoginResponse> login(LoginRequest loginRequest);
}
