package org.example.itkspringmvc.controller;

import org.example.itkspringmvc.exceptions.OrderNotFoundExceptions;
import org.example.itkspringmvc.exceptions.UserNotFoundExceptions;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundExceptions.class)
    public String handleUserNotFoundExceptions(UserNotFoundExceptions userNotFoundExceptions) {
        return userNotFoundExceptions.getMessage();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.badRequest().body(errors);
    }
    @ExceptionHandler(OrderNotFoundExceptions.class)
    public String handleOrderNotFoundExceptions(OrderNotFoundExceptions orderNotFoundExceptions) {
        return orderNotFoundExceptions.getMessage();
    }
}
