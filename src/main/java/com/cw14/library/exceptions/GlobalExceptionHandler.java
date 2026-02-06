package com.cw14.library.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ExceptionResponse<String>> handleNotFoundException(NotFoundException ex) {
        HttpStatus httpStatus = HttpStatus.NOT_FOUND;

        return new ResponseEntity<>(
            new ExceptionResponse<>(httpStatus, ex.getMessage()),
            httpStatus
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse<Map<String, String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
        );

        return new ResponseEntity<>(
            new ExceptionResponse<>(httpStatus, errors),
            httpStatus
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ExceptionResponse<String>> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        HttpStatus httpStatus = HttpStatus.BAD_REQUEST;

        return new ResponseEntity<>(
            new ExceptionResponse<>(httpStatus, ex.getMessage()),
            httpStatus
        );
    }

    // @ExceptionHandler(RuntimeException.class)
    // public ResponseEntity<ExceptionResponse<String>> handleHttpMessageNotReadableException(RuntimeException ex) {
    //     HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
    //
    //     return new ResponseEntity<>(
    //         new ExceptionResponse<>(httpStatus, ex.getMessage()),
    //         httpStatus
    //     );
    // }
}
