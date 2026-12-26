package com.minhthuan.blogplatform.config;

import com.minhthuan.blogplatform.domain.role.entity.Role;
import com.minhthuan.blogplatform.domain.user.repository.UserRepository;
import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import com.minhthuan.blogplatform.exception.CustomerException;
import com.minhthuan.blogplatform.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class AuthenticationConfig {
    private final UserRepository userRepository;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return email -> userRepository.findByEmail(email)
                .map(user -> {
                            List<Role> roles = user.getUserRoles()
                                    .stream().map(UserRole::getRoles)
                                    .toList();
                            return User.builder()
                                    .username(user.getEmail())
                                    .password(user.getPassword())
                                    .authorities(roles.stream()
                                            .map(role -> new SimpleGrantedAuthority(role.getName())).toList())
                                    .build();
                        }
                ).orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public AuditorAware<String> auditorProvider() {
        return new ApplicationAuditAware();
    }
}
