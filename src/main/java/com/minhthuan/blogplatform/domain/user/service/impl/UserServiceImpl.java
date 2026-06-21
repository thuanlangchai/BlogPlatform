package com.minhthuan.blogplatform.domain.user.service.impl;

import com.minhthuan.blogplatform.domain.post.service.PostService;
import com.minhthuan.blogplatform.domain.user.dto.ChangePasswordRequest;
import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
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
import org.springframework.transaction.annotation.Transactional;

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
    private final PostService postService;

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

    @Transactional(readOnly = true)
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

    @Override
    public ApiResponse<?> changePassword(HttpServletRequest request, ChangePasswordRequest changePasswordRequest) {
        User user = getCurrentUser(request);
        if (passwordEncoder.matches(changePasswordRequest.getCurrentPassword(), user.getPassword())) {
            user.setPassword(passwordEncoder.encode(changePasswordRequest.getNewPassword()));
            user.setUpdatedAt(Instant.now());
            userRepository.save(user);
            return new ApiResponse<>("Password changed successfully", null);
        }
        throw new CustomerException(ErrorCode.PASSWORD_MISMATCH);
    }

    @Transactional(readOnly = true)
    @Override
    public ApiResponse<PublicUserResponse> getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CustomerException(ErrorCode.USER_NOT_FOUND));
        PublicUserResponse userResponse = userMapper.toPublicUserResponse(user);
        userResponse.setPostCount(postService.findPostsByUserId(userId));
        return new ApiResponse<>("User retrieved successfully", userResponse);
    }

    private User getCurrentUser(HttpServletRequest request) {
        Long userId = jwtUtils.extractUserId(request);
        return userRepository.findById(userId)
                .orElseThrow(() -> new CustomerException(ErrorCode.USER_NOT_FOUND));
    }
}
