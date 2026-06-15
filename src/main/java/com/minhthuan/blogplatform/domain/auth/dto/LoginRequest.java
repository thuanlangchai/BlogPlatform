package com.minhthuan.blogplatform.domain.auth.dto;

import lombok.Getter;


@Getter
public class LoginRequest {
    private String email;
    private String password;
}
