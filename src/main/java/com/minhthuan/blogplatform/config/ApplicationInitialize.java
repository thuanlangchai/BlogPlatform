package com.minhthuan.blogplatform.config;

import com.minhthuan.blogplatform.domain.role.entity.Role;
import com.minhthuan.blogplatform.domain.role.repository.RoleRepository;
import com.minhthuan.blogplatform.domain.user.entity.Status;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.domain.user.repository.UserRepository;
import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import com.minhthuan.blogplatform.domain.user_role.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class ApplicationInitialize implements ApplicationRunner {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRoleRepository userRoleRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        List<Role> roles = roleRepository.findAll();
        if (roles.isEmpty()) {
            roleRepository.saveAll(List.of(
                    Role.builder()
                            .name("USER")
                            .description("Người dùng đăng ký")
                            .build(),
                    Role.builder()
                            .name("AUTHOR")
                            .description("Được phép viết bài")
                            .build(),
                    Role.builder()
                            .name("ADMIN")
                            .description("Quản trị viên")
                            .build()));
            log.warn("Đã khởi tạo dữ liệu roles");
        }
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            String password = passwordEncoder.encode("password1!");
            userRepository.saveAll(List.of(
                    User.builder()
                            .username("admin")
                            .email("admin@gmail.com")
                            .password(password)
                            .fullName("Admin")
                            .bio("Admin")
                            .createdAt(LocalDateTime.now())
                            .updatedAt(LocalDateTime.now())
                            .build(),
                    User.builder()
                            .username("author")
                            .email("author@gmail.com")
                            .password(password)
                            .fullName("Author")
                            .bio("Author")
                            .createdAt(LocalDateTime.now())
                            .updatedAt(LocalDateTime.now())
                            .build(),
                    User.builder()
                            .username("user")
                            .email("user@gmail.com")
                            .password(password)
                            .fullName("user")
                            .bio("User")
                            .createdAt(LocalDateTime.now())
                            .updatedAt(LocalDateTime.now())
                            .build()
            ));
            log.warn("Đã khởi tạo dữ liệu user");
        }

        List<UserRole> userRoles = userRoleRepository.findAll();
        if (userRoles.isEmpty()) {
            userRoleRepository.saveAll(List.of(
                    UserRole.builder()
                            .createdDate(LocalDateTime.now())
                            .user(userRepository.findByUsername("admin").orElseThrow())
                            .roles(roleRepository.findByName("ADMIN").orElseThrow())
                            .build(),
                    UserRole.builder()
                            .createdDate(LocalDateTime.now())
                            .user(userRepository.findByUsername("author").orElseThrow())
                            .roles(roleRepository.findByName("AUTHOR").orElseThrow())
                            .build(),
                    UserRole.builder()
                            .createdDate(LocalDateTime.now())
                            .user(userRepository.findByUsername("user").orElseThrow())
                            .roles(roleRepository.findByName("USER").orElseThrow())
                            .build()
            ));
             log.warn("Đã khởi tạo dữ liệu user_roles");
        }
    }
}
