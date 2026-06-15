package com.minhthuan.blogplatform.domain.user_role.repository;

import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import com.minhthuan.blogplatform.domain.user_role.key.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {
}
