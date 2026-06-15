package com.minhthuan.blogplatform.domain.auth.dto;

import com.minhthuan.blogplatform.domain.user.dto.UserResponse;
import com.minhthuan.blogplatform.domain.user.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {
    private String accessToken;
    private String refreshToken;
    private Long expiresIn;
    private String tokenType;
    private UserResponse userResponse;
}
