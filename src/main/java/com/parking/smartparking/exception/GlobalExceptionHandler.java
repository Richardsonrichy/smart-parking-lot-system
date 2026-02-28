package com.parking.smartparking.exception;

import com.parking.smartparking.dto.ApiResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ==============================
    // Business Logic Errors
    // ==============================
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalState(IllegalStateException ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(
                        "ERROR",
                        ex.getMessage(),
                        null
                );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // ==============================
    // Database Constraint Errors
    // ==============================
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleDuplicate(DataIntegrityViolationException ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(
                        "ERROR",
                        "Duplicate vehicle entry not allowed.",
                        null
                );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // ==============================
    // Validation Errors (@Valid)
    // ==============================
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidation(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ApiResponse<Object> response =
                new ApiResponse<>(
                        "ERROR",
                        message,
                        null
                );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}