package com.minhthuan.blogplatform.domain.user.service;

import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.response.ApiResponse;

import java.util.Optional;

public interface UserService {
    ApiResponse<User> save(User user);
    Optional<User> findByEmail(String email);
}
