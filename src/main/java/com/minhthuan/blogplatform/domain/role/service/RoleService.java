package com.minhthuan.blogplatform.domain.role.service;

import com.minhthuan.blogplatform.domain.role.entity.Role;

import java.util.Optional;

public interface RoleService {
    Optional<Role> getRoleByName(String name);
}
