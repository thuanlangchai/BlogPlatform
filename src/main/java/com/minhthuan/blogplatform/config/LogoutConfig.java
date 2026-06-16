package com.minhthuan.blogplatform.config;

import com.minhthuan.blogplatform.domain.token.entity.Token;
import com.minhthuan.blogplatform.domain.token.serivce.TokenService;
import com.minhthuan.blogplatform.security.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;

@Configuration
@RequiredArgsConstructor
public class LogoutConfig implements LogoutHandler {
    private final JwtUtils jwtUtils;
    private final TokenService tokenService;

    @Override
    public void logout(HttpServletRequest request, HttpServletResponse response, @Nullable Authentication authentication) {
        String accessToken = jwtUtils.getTokenFromHeader(request);
        if (accessToken != null) {
            Token token = tokenService.findByToken(accessToken).orElse(null);
            if (token != null) {
                token.setExpired(true);
                token.setRevoked(true);
                tokenService.update(token);
            }
        }
    }
}
