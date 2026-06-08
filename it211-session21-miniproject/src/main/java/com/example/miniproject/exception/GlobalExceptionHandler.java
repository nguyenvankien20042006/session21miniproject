package com.example.miniproject.exception;

import com.example.miniproject.model.dto.response.ApiDataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiDataResponse<?>> handleNotFound(NotFoundException exception) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                exception.getMessage(),
                null,
                HttpStatus.NOT_FOUND
        ), HttpStatus.NOT_FOUND);
    }
}
