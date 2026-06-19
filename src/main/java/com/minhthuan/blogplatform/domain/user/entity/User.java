package com.minhthuan.blogplatform.domain.user.entity;

import com.minhthuan.blogplatform.domain.image.entity.Image;
import com.minhthuan.blogplatform.domain.token.entity.Token;
import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import java.time.Instant;
import java.util.List;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "users")
//@SoftDelete(columnName = "deleted_at")
@SQLDelete(sql = """
            UPDATE users SET deleted_at = NOW() WHERE id = ?
        """)
@SQLRestriction("deleted_at IS NULL")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private  String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name")
    private String fullName;

    private String bio;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

    private Instant lastLoginAt;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @OneToMany(mappedBy = "user")
    private Set<UserRole> userRoles;

    @OneToMany(mappedBy = "user")
    private List<Token> tokens;

    @OneToMany(mappedBy = "user")
    private Set<Image> images;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "avatar_id")
    private Image image;


}
