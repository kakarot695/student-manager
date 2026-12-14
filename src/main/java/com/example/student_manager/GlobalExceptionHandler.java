package com.example.student_manager;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.validation.FieldError;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<String> handleNotFound(StudentNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Map<String, String>> handleInvalid(MethodArgumentNotValidException ex) {

   
    Map<String, String> errors = new HashMap<>();

  
    List<FieldError> mistakes = ex.getBindingResult().getFieldErrors();

   
    for (FieldError mistake : mistakes) {
        String fieldName = mistake.getField();
        String message = mistake.getDefaultMessage();

       
        errors.put(fieldName, message);
    }

    
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
}
}
