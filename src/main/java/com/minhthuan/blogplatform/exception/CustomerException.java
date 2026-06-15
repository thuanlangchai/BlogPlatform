package com.minhthuan.blogplatform.exception;

import lombok.Getter;

@Getter
public class CustomerException extends RuntimeException{
    private final ErrorCode errorCode;
    public  CustomerException(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }
}
