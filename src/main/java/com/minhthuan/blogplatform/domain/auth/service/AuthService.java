package com.minhthuan.blogplatform.domain.auth.service;

import com.minhthuan.blogplatform.domain.auth.dto.login_dto.LoginRequest;
import com.minhthuan.blogplatform.domain.auth.dto.login_dto.LoginResponse;
import com.minhthuan.blogplatform.domain.auth.dto.refresh_dto.RefreshRequest;
import com.minhthuan.blogplatform.domain.auth.dto.refresh_dto.RefreshResponse;
import com.minhthuan.blogplatform.domain.auth.dto.register_dto.RegisterRequest;
import com.minhthuan.blogplatform.domain.auth.dto.register_dto.RegisterResponse;
import com.minhthuan.blogplatform.response.ApiResponse;

public interface AuthService {
    ApiResponse<RegisterResponse> register(RegisterRequest registerRequest);
    ApiResponse<LoginResponse> login(LoginRequest loginRequest);
    ApiResponse<RefreshResponse> refresh(RefreshRequest refreshToken);
}
