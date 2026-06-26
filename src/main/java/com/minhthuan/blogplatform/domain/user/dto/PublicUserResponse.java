package com.minhthuan.blogplatform.domain.user.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PublicUserResponse {
    private Long id;
    private String username;
    private String fullName;
    private String bio;
    private String avatarUrl;
    private Long postCount;
}
