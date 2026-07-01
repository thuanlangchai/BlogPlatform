package com.minhthuan.blogplatform.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@Getter
public enum ErrorCode {
    PASSWORD_MISMATCH(400, "Password mismatch", HttpStatus.BAD_REQUEST),
    TOKEN_NOT_FOUND(404, "Token not found", HttpStatus.NOT_FOUND),
    USERNAME_ALREADY_EXISTS(400, "User already exists", HttpStatus.BAD_REQUEST),
    EMAIL_ALREADY_EXISTS(400, "Email already exists", HttpStatus.BAD_REQUEST),
    AUTHENTICATION_FAILED(401, "Authentication failed", HttpStatus.UNAUTHORIZED),
    FORBIDDEN(403, "Forbidden", HttpStatus.FORBIDDEN),
    USER_NOT_FOUND(404, "User not found", HttpStatus.NOT_FOUND),
    NOT_FOUND(404, "Data not found", HttpStatus.NOT_FOUND);

    private int code;
    private String message;
    private HttpStatus status;
}
