package com.example.emp.exception;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.web.bind.MethodArgumentNotValidException;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.AccessDeniedException;
//import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {
	
	// Handle Resource Not Found Exception (404)
//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<Map<String, Object>>
//            handleResourceNotFoundException(ResourceNotFoundException ex) {
//
//        return buildErrorResponse(
//                HttpStatus.NOT_FOUND,
//                ex.getMessage());
//    }
	
    // 400 - Bad Request (Validation Errors)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>>
            handleValidationException(MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                        error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                message);
    }
    
// // 401 - Unauthorized (Authentication Failed)
//    @ExceptionHandler(BadCredentialsException.class)
//    public ResponseEntity<Map<String, Object>>
//            handleBadCredentialsException(BadCredentialsException ex) {
//
//        return buildErrorResponse(
//                HttpStatus.UNAUTHORIZED,
//                "Invalid username or password");
//    }

    // 403 - Forbidden (Access Denied)
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String, Object>> handleAccessDeniedException(AccessDeniedException ex){
    	return buildErrorResponse(
    			HttpStatus.FORBIDDEN,
    			"Access deied");
    }
    
    // 404 - Resource Not Found 
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>>
            handleResourceNotFoundException(ResourceNotFoundException ex) {

        return buildErrorResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage());
    }
    
    // 405 - Method Not Allowed
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFoundException(HttpRequestMethodNotSupportedException ex){
    	return buildErrorResponse(
    			HttpStatus.METHOD_NOT_ALLOWED,
    			"Http method not allowed");
    }
    
    // 409 - Conflict (Duplicate Resource)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>>
            handleIllegalArgumentException(
                    IllegalArgumentException ex) {

        return buildErrorResponse(
                HttpStatus.CONFLICT,
                ex.getMessage());
    }
    
    // 409 - Conflict (Duplicate Resource)
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicateResourceException(DuplicateResourceException ex){
    	return buildErrorResponse(
    			HttpStatus.CONFLICT, 
    			ex.getMessage());
    }
    
 // 500 - Internal Server Error
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>>
            handleGenericException(Exception ex) {

        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ex.getMessage());
    }
    
    // 503 - Service Unavailable
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>>
            handleIllegalStateException(
                    IllegalStateException ex) {

        return buildErrorResponse(
                HttpStatus.SERVICE_UNAVAILABLE,
                ex.getMessage());
    }
    

    // Common method to build structured error response
    private ResponseEntity<Map<String, Object>>
            buildErrorResponse(HttpStatus status, String message) {

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", status.value());
        response.put("error", status.getReasonPhrase());
        response.put("message", message);

        return new ResponseEntity<>(response, status);
    }

    


}
