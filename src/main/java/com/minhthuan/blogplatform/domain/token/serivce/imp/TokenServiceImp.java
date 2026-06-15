package com.minhthuan.blogplatform.domain.token.serivce.imp;

import com.minhthuan.blogplatform.domain.token.entity.Token;
import com.minhthuan.blogplatform.domain.token.repository.TokenRepository;
import com.minhthuan.blogplatform.domain.token.serivce.TokenService;
import com.minhthuan.blogplatform.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TokenServiceImp implements TokenService {
    private  final TokenRepository tokenRepository;

    @Override
    public ApiResponse<Token> save(Token token) {
        Token savedToken = tokenRepository.save(token);
        return new ApiResponse<>("Token saved successfully", savedToken);
    }
}
