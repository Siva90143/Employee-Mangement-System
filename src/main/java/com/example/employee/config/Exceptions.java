package com.example.employee.config;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class Exceptions {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidationExceptions(MethodArgumentNotValidException ex) {
	    Map<String, Object> errors = new HashMap<>();
	    errors.put("timestamp", LocalDateTime.now());
	    errors.put("status", HttpStatus.BAD_REQUEST.value());
	    errors.put("error", "Validation Failed");

	    Map<String, String> fieldErrors = new HashMap<>();
	    ex.getBindingResult().getFieldErrors().forEach(err -> {
	        fieldErrors.put(err.getField(), err.getDefaultMessage());
	    });

	    errors.put("fieldErrors", fieldErrors);

	    return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	}
	
}
