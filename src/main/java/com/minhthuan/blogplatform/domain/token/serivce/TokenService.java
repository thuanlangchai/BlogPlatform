package com.minhthuan.blogplatform.domain.token.serivce;

import com.minhthuan.blogplatform.domain.token.entity.Token;
import com.minhthuan.blogplatform.response.ApiResponse;

public interface TokenService {
    ApiResponse<Token> save(Token token);

}
