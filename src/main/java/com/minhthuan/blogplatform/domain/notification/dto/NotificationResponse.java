package com.minhthuan.blogplatform.domain.notification.dto;

import com.minhthuan.blogplatform.domain.notification.entity.Type;
import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class NotificationResponse {
    private Long id;
    private Type type;
    private String message;
    private String actorFullName;
    private String redirectUrl;
    private boolean isRead;
    private Instant createdAt;
}
