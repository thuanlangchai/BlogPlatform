package com.minhthuan.blogplatform.security.utils;

import com.minhthuan.blogplatform.exception.CustomerException;
import com.minhthuan.blogplatform.exception.ErrorCode;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtils {
    @Value("${jwt.secret}")
    private String SECRET_KEY;
    @Value("${jwt.access-token-expiration}")
    private Long ACCESS_TOKEN_EXPIRATION;
    @Value("${jwt.refresh-token-expiration}")
    private Long REFRESH_TOKEN_EXPIRATION;

    public SecretKey getKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }


    public String getTokenFromHeader(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        return null;
    }

    public String generateAccessToken(String username, String email, List<String> roles, Long userId) {
        return Jwts.builder()
                .subject(username)
                .claim("id", userId)
                .claim("email", email)
                .claim("roles", roles)
                .claim("type", "access")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + ACCESS_TOKEN_EXPIRATION))
                .signWith(getKey())
                .compact();
    }

    public String generateRefreshToken(String username, String email, List<String> roles, Long userId) {
        return Jwts.builder()
                .subject(username)
                .claim("id", userId)
                .claim("email", email)
                .claim("roles", roles)
                .claim("type", "refresh")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + REFRESH_TOKEN_EXPIRATION))
                .signWith(getKey())
                .compact();
    }

    public List<?> extractRoles(String token) {
        Claims claims = parseToken(token);
        return claims.get("roles", List.class);
    }


    public boolean isAccessTokenValid(String token) {
        Claims claims = parseToken(token);
        return claims.get("type", String.class).equals("access") && claims.getExpiration().after(new Date());
    }


    public boolean isRefreshTokenValid(String token) {
        Claims claims = parseToken(token);
        return claims.get("type", String.class).equals("refresh") && claims.getExpiration().after(new Date());
    }

    public Claims parseToken(String token) {
        if (token == null) {
            throw new CustomerException(ErrorCode.AUTHENTICATION_FAILED);
        }
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public Long getAccessTokenExpiration() {
        return ACCESS_TOKEN_EXPIRATION;
    }

    public String extractEmail(String token) {
        return parseToken(token).get("email", String.class);
    }

    public Long extractUserId(String token) {
        return parseToken(token).get("id", Long.class);
    }

    public  String extractUsername(String token) {
        return parseToken(token).getSubject();
    }


    public Long extractUserId(HttpServletRequest request) {
        String token = getTokenFromHeader(request);
        if (token == null) {
            throw new CustomerException(ErrorCode.AUTHENTICATION_FAILED);
        }
        return parseToken(token).get("id", Long.class);
    }

}
