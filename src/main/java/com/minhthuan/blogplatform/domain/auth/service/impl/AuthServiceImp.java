package com.minhthuan.blogplatform.domain.auth.service.impl;

import com.minhthuan.blogplatform.domain.auth.dto.LoginRequest;
import com.minhthuan.blogplatform.domain.auth.dto.LoginResponse;
import com.minhthuan.blogplatform.domain.auth.dto.RegisterRequest;
import com.minhthuan.blogplatform.domain.auth.dto.RegisterResponse;
import com.minhthuan.blogplatform.domain.auth.mapper.AuthMapper;
import com.minhthuan.blogplatform.domain.auth.service.AuthService;
import com.minhthuan.blogplatform.domain.role.repository.RoleRepository;
import com.minhthuan.blogplatform.domain.token.entity.Token;
import com.minhthuan.blogplatform.domain.token.serivce.TokenService;
import com.minhthuan.blogplatform.domain.user.dto.UserResponse;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.domain.user.mapper.UserMapper;
import com.minhthuan.blogplatform.domain.user.repository.UserRepository;
import com.minhthuan.blogplatform.domain.user.service.impl.UserService;
import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import com.minhthuan.blogplatform.domain.user_role.service.UserRoleService;
import com.minhthuan.blogplatform.exception.CustomerException;
import com.minhthuan.blogplatform.exception.ErrorCode;
import com.minhthuan.blogplatform.response.ApiResponse;
import com.minhthuan.blogplatform.security.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImp implements AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtUtils jwtUtils;
    private final UserService userService;
    private final AuthMapper authMapper;
    private final AuthenticationManager authenticationManager;
    private final UserRoleService userRoleService;
    private final TokenService tokenService;
    private final UserMapper userMapper;

    @Override
    public ApiResponse<RegisterResponse> register(RegisterRequest registerRequest) {
        User user = authMapper.toUser(registerRequest);
        userService.save(user);
        UserRole userRole = UserRole.builder()
                .createdDate(LocalDateTime.now())
                .user(user)
                .roles(roleRepository.findByName("USER").orElseThrow())
                .build();
        userRoleService.saveUserRole(userRole);
        RegisterResponse registerResponse = authMapper.toRegisterResponse(user);
        return new ApiResponse<>("User registered successfully", registerResponse);
    }

    @Override
    public ApiResponse<LoginResponse> login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(() -> new CustomerException(ErrorCode.USER_NOT_FOUND));
        String accessToken = jwtUtils.generateAccessToken(user.getFullName(), user.getEmail(), user.getUser_roles());
        String refreshToken = jwtUtils.generateRefreshToken(user.getFullName(), user.getEmail(), user.getUser_roles());

        UserResponse userResponse = userMapper.toUserResponse(user);
        List<String> roles = user.getUser_roles().stream()
                .map(userRoles -> userRoles.getRoles().getName())
                .toList();
        userResponse.setRoles(roles);

        LoginResponse loginResponse = LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtUtils.getAccessTokenExpiration())
                .tokenType("Bearer")
                .userResponse(userResponse)
                .build();

        Token token = Token.builder()
                .user(user)
                .token(refreshToken)
                .revoked(false)
                .expired(false)
                .build();
        tokenService.save(token);
        return new  ApiResponse<>("Login successful", loginResponse);
    }
}
