package com.minhthuan.blogplatform.domain.auth.dto.register_dto;

import lombok.Getter;

@Getter
public class RegisterRequest {
    private String username;
    private String email;
    private String password;
    private String fullName;
}
