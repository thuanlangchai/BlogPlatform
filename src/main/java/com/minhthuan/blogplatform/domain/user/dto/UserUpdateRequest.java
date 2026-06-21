package com.minhthuan.blogplatform.domain.user.dto;

import lombok.Getter;


@Getter
public class UserUpdateRequest {
    private String fullName;
    private String bio;
}
