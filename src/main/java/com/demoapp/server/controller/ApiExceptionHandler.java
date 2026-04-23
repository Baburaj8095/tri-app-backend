package com.demoapp.server.controller;

import com.demoapp.server.dto.AuthDtos;
import com.demoapp.server.service.OtpService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<AuthDtos.ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        return ResponseEntity.badRequest().body(new AuthDtos.ErrorResponse("Validation failed"));
    }

    @ExceptionHandler(OtpService.OtpThrottleException.class)
    public ResponseEntity<AuthDtos.ErrorResponse> handleThrottle(OtpService.OtpThrottleException ex) {
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(new AuthDtos.ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<AuthDtos.ErrorResponse> handleBadRequest(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(new AuthDtos.ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<AuthDtos.ErrorResponse> handleInvalidState(IllegalStateException ex) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(new AuthDtos.ErrorResponse(ex.getMessage()));
    }
}