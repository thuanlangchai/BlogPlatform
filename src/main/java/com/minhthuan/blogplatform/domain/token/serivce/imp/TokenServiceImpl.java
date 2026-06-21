package com.minhthuan.blogplatform.domain.token.serivce.imp;

import com.minhthuan.blogplatform.domain.token.entity.Token;
import com.minhthuan.blogplatform.domain.token.repository.TokenRepository;
import com.minhthuan.blogplatform.domain.token.serivce.TokenService;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.exception.CustomerException;
import com.minhthuan.blogplatform.exception.ErrorCode;
import com.minhthuan.blogplatform.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {
    private final TokenRepository tokenRepository;


    @Override
    public ApiResponse<Token> save(User user, String refreshToken) {
        Token token = Token.builder()
                .user(user)
                .token(refreshToken)
                .revoked(false)
                .expired(false)
                .build();
        return new ApiResponse<>("Token saved successfully", tokenRepository.save(token));
    }

    @Override
    public void update(Token token) {
        if (tokenRepository.existsByToken(token.getToken())) {
            tokenRepository.save(token);
        }
    }

    @Override
    public Token findByUser(User user) {
        return tokenRepository.findByUser(user)
                .orElseThrow(() -> new CustomerException(ErrorCode.TOKEN_NOT_FOUND));
    }

    @Override
    public Optional<Token> findByToken(String token) {
        return tokenRepository.findByToken(token);
    }

    @Override
    public boolean isValid(Token token) {
        Optional<Token> isExistToken = tokenRepository.findByToken(token.getToken());
        if (isExistToken.isPresent()) {
            Token existToken = isExistToken.get();
            return !existToken.isRevoked() && !existToken.isExpired();
        }
        return false;
    }
}
