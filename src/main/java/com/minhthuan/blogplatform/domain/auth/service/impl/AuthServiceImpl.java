package com.minhthuan.blogplatform.domain.auth.service.impl;

import com.minhthuan.blogplatform.domain.auth.dto.login_dto.LoginRequest;
import com.minhthuan.blogplatform.domain.auth.dto.login_dto.LoginResponse;
import com.minhthuan.blogplatform.domain.auth.dto.refresh_dto.RefreshRequest;
import com.minhthuan.blogplatform.domain.auth.dto.refresh_dto.RefreshResponse;
import com.minhthuan.blogplatform.domain.auth.dto.register_dto.RegisterRequest;
import com.minhthuan.blogplatform.domain.auth.dto.register_dto.RegisterResponse;
import com.minhthuan.blogplatform.domain.auth.mapper.AuthMapper;
import com.minhthuan.blogplatform.domain.auth.service.AuthService;
import com.minhthuan.blogplatform.domain.role.service.RoleService;
import com.minhthuan.blogplatform.domain.token.entity.Token;
import com.minhthuan.blogplatform.domain.token.serivce.TokenService;
import com.minhthuan.blogplatform.domain.user.dto.UserResponse;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.domain.user.mapper.UserMapper;
import com.minhthuan.blogplatform.domain.user.service.UserService;
import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import com.minhthuan.blogplatform.domain.user_role.service.UserRoleService;
import com.minhthuan.blogplatform.exception.CustomerException;
import com.minhthuan.blogplatform.exception.ErrorCode;
import com.minhthuan.blogplatform.response.ApiResponse;
import com.minhthuan.blogplatform.security.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Principal;
import java.time.Instant;
import java.util.List;
import java.util.Objects;


@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final RoleService roleService;
    private final JwtUtils jwtUtils;
    private final UserService userService;
    private final AuthMapper authMapper;
    private final AuthenticationManager authenticationManager;
    private final UserRoleService userRoleService;
    private final TokenService tokenService;
    private final UserMapper userMapper;


    @Override
    @Transactional
    public ApiResponse<RegisterResponse> register(RegisterRequest registerRequest) {
        User user = authMapper.toUser(registerRequest);
        userService.save(user);
        UserRole userRole = UserRole.builder()
                .createdDate(Instant.now())
                .user(user)
                .roles(roleService.getRoleByName("USER").orElseThrow())
                .build();
        userRoleService.saveUserRole(userRole);

        RegisterResponse registerResponse = authMapper.toRegisterResponse(user);
        return new ApiResponse<>("User registered successfully", registerResponse);
    }

    @Override
    @Transactional
    public ApiResponse<LoginResponse> login(LoginRequest loginRequest) {
        authenticate(loginRequest);

        User user = userService.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new CustomerException(ErrorCode.USER_NOT_FOUND));

        LoginResponse loginResponse = generateLoginResponse(user);

        tokenService.save(user, loginResponse.getRefreshToken());

        return new ApiResponse<>("Login successful", loginResponse);
    }

    @Transactional
    @Override
    public ApiResponse<RefreshResponse> refresh(RefreshRequest refreshRequest) {
        String refreshToken = refreshRequest.getRefreshToken();
        Token token  = Token.builder()
                .token(refreshToken)
                .build();
        if (!jwtUtils.isRefreshTokenValid(refreshToken) || !tokenService.isValid(token)) {
            throw new CustomerException(ErrorCode.AUTHENTICATION_FAILED);
        }
        Claims claims = jwtUtils.parseToken(refreshToken);
        Long id = claims.get("id", Long.class);
        String email = claims.get("email", String.class);
        String username = claims.getSubject();
        Long expiration = jwtUtils.getAccessTokenExpiration();

        List<String> roles = claims.get("roles", List.class);



        String accessToken = jwtUtils.generateAccessToken(username, email, roles, id);
        RefreshResponse response = RefreshResponse.builder()
                .accessToken(accessToken)
                .expires_in(expiration)
                .build();
        return new ApiResponse<>("Token refreshed successfully", response);
    }


    private void authenticate(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );
    }

    private LoginResponse generateLoginResponse(User user) {
        List<String> roles = user.getUserRoles().stream()
                .map(role -> role.getRoles().getName())
                .toList();

        String accessToken = jwtUtils.generateAccessToken(user.getUsername(), user.getEmail(), roles, user.getId());
        String refreshToken = jwtUtils.generateRefreshToken(user.getUsername(), user.getEmail(), roles, user.getId());

        UserResponse userResponse = userMapper.toUserResponse(user);

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtUtils.getAccessTokenExpiration())
                .tokenType("Bearer")
                .userResponse(userResponse)
                .build();
    }

}
