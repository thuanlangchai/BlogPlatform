package com.minhthuan.blogplatform.domain.user.service;

import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.response.ApiResponse;

public interface IUserService {
    ApiResponse<User> save(User user);
}
