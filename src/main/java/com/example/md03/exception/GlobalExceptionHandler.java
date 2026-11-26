package com.example.md03.exception;

import com.example.md03.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

// bat moi loi va tra ve dung khung api
@RestControllerAdvice
public class GlobalExceptionHandler {

    // loi validate (@Valid) -> 400, errors = {ten truong: thong bao}
    @ExceptionHandler(BindException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidation(BindException ex) {
        Map<String, String> errors = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));
        return build(HttpStatus.BAD_REQUEST, "Dữ liệu không hợp lệ", errors);
    }

    @ExceptionHandler(DuplicateResourceException.class)   // trung ten -> 409
    public ResponseEntity<ApiResponse<Object>> handleDuplicate(DuplicateResourceException ex) {
        return build(HttpStatus.CONFLICT, ex.getMessage(), Map.of("buildingName", ex.getMessage()));
    }

    @ExceptionHandler(ResourceNotFoundException.class)    // khong tim thay -> 404
    public ResponseEntity<ApiResponse<Object>> handleNotFound(ResourceNotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    @ExceptionHandler(BadRequestException.class)          // yeu cau sai nghiep vu -> 400
    public ResponseEntity<ApiResponse<Object>> handleBadRequest(BadRequestException ex) {
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
    }

    private ResponseEntity<ApiResponse<Object>> build(HttpStatus status, String msg, Object errors) {
        return ResponseEntity.status(status).body(ApiResponse.error(status, msg, errors));
    }
}