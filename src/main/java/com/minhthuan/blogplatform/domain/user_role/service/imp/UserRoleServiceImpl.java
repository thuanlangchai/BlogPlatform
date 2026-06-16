package com.minhthuan.blogplatform.domain.user_role.service.imp;

import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import com.minhthuan.blogplatform.domain.user_role.repository.UserRoleRepository;
import com.minhthuan.blogplatform.domain.user_role.service.UserRoleService;
import com.minhthuan.blogplatform.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserRoleServiceImpl implements UserRoleService {
    private final UserRoleRepository userRoleRepository;

    @Override
    public ApiResponse<UserRole> saveUserRole(UserRole userRole) {
        UserRole savedUserRole = userRoleRepository.save(userRole);
        return new ApiResponse<>("User role created successfully", savedUserRole);
    }
}
