package com.minhthuan.blogplatform.domain.role.entity;

import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    @OneToMany(mappedBy = "roles")
    private Set<UserRole> user_roles;
}
