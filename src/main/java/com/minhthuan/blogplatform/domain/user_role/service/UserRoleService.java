package com.minhthuan.blogplatform.domain.user_role.service;

import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import com.minhthuan.blogplatform.response.ApiResponse;

public interface UserRoleService {
    ApiResponse<UserRole> saveUserRole(UserRole userRole);
}
