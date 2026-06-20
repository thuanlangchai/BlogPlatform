package com.minhthuan.blogplatform.domain.auth.dto.refresh_dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class RefreshResponse {
    private String accessToken;
    private Long expires_in;
}
