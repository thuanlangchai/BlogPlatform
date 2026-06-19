package com.minhthuan.blogplatform.domain.user.service;

import com.minhthuan.blogplatform.domain.user.dto.UserResponse;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Optional;

public interface UserService {
    ApiResponse<User> save(User user);
    Optional<User> findByEmail(String email);
    ApiResponse<UserResponse> getMe(HttpServletRequest request);
}
