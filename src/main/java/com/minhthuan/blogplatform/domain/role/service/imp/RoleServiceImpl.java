package com.minhthuan.blogplatform.domain.role.service.imp;

import com.minhthuan.blogplatform.domain.role.entity.Role;
import com.minhthuan.blogplatform.domain.role.repository.RoleRepository;
import com.minhthuan.blogplatform.domain.role.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;

    @Override
    public Optional<Role> getRoleByName(String name) {
        return roleRepository.findByName(name);
    }
}
