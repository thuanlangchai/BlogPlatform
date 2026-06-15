package com.minhthuan.blogplatform.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"timestamp","code", "message", "data"})
public class ApiResponse<T> {
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
    private int code;
    private String message;
    private T data;

    public ApiResponse(String message, T data) {
        this.timestamp = LocalDateTime.now();
        this.code = 200;
        this.message = message;
        this.data = data;
    }
}
