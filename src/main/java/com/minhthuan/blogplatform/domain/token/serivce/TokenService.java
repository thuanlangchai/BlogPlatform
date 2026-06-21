package com.minhthuan.blogplatform.domain.token.serivce;

import com.minhthuan.blogplatform.domain.token.entity.Token;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.response.ApiResponse;

import java.util.Optional;

public interface TokenService {
    ApiResponse<Token> save(User user, String refreshToken);
    void update(Token token);
    Token findByUser(User user);
    Optional<Token> findByToken(String token);
    boolean isValid(Token token);
}
