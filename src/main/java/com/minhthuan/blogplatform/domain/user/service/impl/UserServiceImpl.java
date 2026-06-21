package com.minhthuan.blogplatform.domain.user.service.impl;

import com.minhthuan.blogplatform.domain.user.dto.UserResponse;
import com.minhthuan.blogplatform.domain.user.dto.UserUpdateRequest;
import com.minhthuan.blogplatform.domain.user.entity.Status;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.domain.user.mapper.UserMapper;
import com.minhthuan.blogplatform.domain.user.repository.UserRepository;
import com.minhthuan.blogplatform.domain.user.service.UserService;
import com.minhthuan.blogplatform.exception.CustomerException;
import com.minhthuan.blogplatform.exception.ErrorCode;
import com.minhthuan.blogplatform.response.ApiResponse;
import com.minhthuan.blogplatform.security.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final UserMapper userMapper;

    @Override
    public void save(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new CustomerException(ErrorCode.USERNAME_ALREADY_EXISTS);
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new CustomerException(ErrorCode.EMAIL_ALREADY_EXISTS);
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setStatus(Status.ACTIVE);
        user.setCreatedAt(Instant.now());
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public ApiResponse<UserResponse> getMe(HttpServletRequest request) {
        User user = getCurrentUser(request);
        UserResponse userResponse = userMapper.toUserResponse(user);
        return new ApiResponse<>("User retrieved successfully", userResponse);
    }

    @Override
    public ApiResponse<UserResponse> updateMe(HttpServletRequest request, UserUpdateRequest userUpdateRequest) {
        User user = getCurrentUser(request);
        userMapper.updateUserFromDto(userUpdateRequest, user);
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        UserResponse userResponse = userMapper.toUserResponse(user);
        return new ApiResponse<>("User updated successfully", userResponse);
    }

    private User getCurrentUser(HttpServletRequest request) {
        Long userId = jwtUtils.extractUserId(request);
        return userRepository.findById(userId)
                .orElseThrow(() -> new CustomerException(ErrorCode.USER_NOT_FOUND));
    }
}
