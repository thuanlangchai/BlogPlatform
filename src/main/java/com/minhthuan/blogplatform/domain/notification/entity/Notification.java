package com.minhthuan.blogplatform.domain.notification.entity;

import com.minhthuan.blogplatform.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "recipient_id", nullable = false)
    private User recipient;

    @ManyToOne
    @JoinColumn(name = "actor_id", nullable = false)
    private User actor;

    @Enumerated(EnumType.STRING)
    private Type type;

    @Column(columnDefinition = "text not null")
    private String message;

    @Column(name="redirect_url", columnDefinition = "varchar(255)")
    private String redirectUrl;

    @Builder.Default
    private boolean isRead = false;
    private LocalDateTime createdAt;
}
