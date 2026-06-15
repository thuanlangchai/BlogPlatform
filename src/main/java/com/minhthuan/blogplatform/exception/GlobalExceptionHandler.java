package com.minhthuan.blogplatform.exception;

import com.minhthuan.blogplatform.response.ApiResponse;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CustomerException.class)
    ResponseEntity<ApiResponse<?>> handleCustomerException(CustomerException e){
        ErrorCode errorCode = e.getErrorCode();
        ApiResponse<?> apiResponse = ApiResponse.builder()
                .code(errorCode.getCode())
                .message(errorCode.getMessage())
                .build();
        return ResponseEntity.status(errorCode.getStatus())
                .body(apiResponse);
    }

    @ExceptionHandler(NoSuchElementException.class)
    ResponseEntity<ApiResponse<?>> handleNoSuchElementException(NoSuchElementException e){
        ApiResponse<?> apiResponse = ApiResponse.builder()
                .code(404)
                .message(e.getMessage())
                .build();
        return ResponseEntity.status(404)
                .body(apiResponse);
     }

     @ExceptionHandler(HttpMessageNotReadableException.class)
        ResponseEntity<ApiResponse<?>> handleHttpMessageNotReadableException(HttpMessageNotReadableException e){
            ApiResponse<?> apiResponse = ApiResponse.builder()
                    .code(400)
                    .message(e.getMessage())
                    .build();
            return ResponseEntity.status(400)
                    .body(apiResponse);
        }

     @ExceptionHandler(DataIntegrityViolationException.class)
        ResponseEntity<ApiResponse<?>> handleDataIntegrityViolationException(DataIntegrityViolationException e){
            ApiResponse<?> apiResponse = ApiResponse.builder()
                    .code(409)
                    .message(e.getMessage())
                    .build();
            return ResponseEntity.status(409)
                    .body(apiResponse);
        }


    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<?>> handleBadCredentialsException(
            BadCredentialsException e) {

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .code(401)
                .message("Invalid email or password")
                .build();

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(apiResponse);
    }


     @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ApiResponse<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        String message = fieldErrors.get(0).getDefaultMessage();

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .code(400)
                .message(message)
                .build();
        return ResponseEntity.status(400)
                .body(apiResponse);
     }


    @ExceptionHandler(Exception.class)
    ResponseEntity<ApiResponse<?>> handleException(Exception e){
        ApiResponse<?> apiResponse = ApiResponse.builder()
                .code(500)
                .message(e.getMessage())
                .build();
        return ResponseEntity.status(500)
                .body(apiResponse);
    }
}
