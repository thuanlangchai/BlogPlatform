package com.minhthuan.blogplatform.domain.auth.service.impl;

import com.minhthuan.blogplatform.domain.auth.dto.RegisterRequest;
import com.minhthuan.blogplatform.domain.auth.dto.RegisterResponse;
import com.minhthuan.blogplatform.domain.auth.mapper.AuthMapper;
import com.minhthuan.blogplatform.domain.auth.service.AuthService;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.domain.user.service.impl.UserService;
import com.minhthuan.blogplatform.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImp implements AuthService {
    private final UserService userService;
    private final AuthMapper authMapper;

    @Override
    public ApiResponse<RegisterResponse> register(RegisterRequest registerRequest) {
        User user = authMapper.toUser(registerRequest);
        userService.save(user);
        RegisterResponse registerResponse = authMapper.toRegisterResponse(user);
        return new ApiResponse<>("User registered successfully", registerResponse);
    }
}
