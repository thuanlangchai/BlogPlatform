package com.minhthuan.blogplatform.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@Builder
public class ApiResponse<T> {
    private int code;
    private String message;
    private T data;

    public ApiResponse(String message, T data) {
        this.code = 200;
        this.message = message;
        this.data = data;
    }
}
