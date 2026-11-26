package com.example.md03.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor


public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private Object error;
    private int httpStatus;

    public static <T> ApiResponse<T> success(HttpStatus status , String message, T data) {
        return new ApiResponse<>(true, message, data, null, status.value());
    }

    public static <T> ApiResponse<T> error(HttpStatus status , String message, Object error) {
        return new ApiResponse<>(false, message, null, error, status.value());
    }
}
