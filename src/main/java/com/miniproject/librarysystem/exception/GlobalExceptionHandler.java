package com.miniproject.librarysystem.exception;

import com.miniproject.librarysystem.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

//    Map<String, String> errors = new HashMap<>();
//    Map<String, Object> responseBody = new HashMap<>();


    // Spring @Valid error handling
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleInputErrors(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ErrorResponse errorResponse = new ErrorResponse();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        errorResponse.setStatus("Failed");
        errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
        errorResponse.setErrorMessage("Invalid or Missing Input");
        errorResponse.setErrors(errors); // show all errors
        errorResponse.setException("MethodArgumentNotValidException");
        errorResponse.setTimestamp(new Timestamp(System.currentTimeMillis()));
        return ResponseEntity.badRequest().body(errorResponse);
    }

    /* old version */
    // Spring @Valid error handling
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, Object>> handleInputErrors(MethodArgumentNotValidException ex) {
//
//        Map<String, String> errors = new HashMap<>();
//        Map<String, Object> responseBody = new HashMap<>();
//
//        ex.getBindingResult().getFieldErrors().forEach(error -> {
//            errors.put(error.getField(), error.getDefaultMessage());
//        });
//
//        responseBody.put("timeStamp", ZonedDateTime.now());
//        responseBody.put("statusCode", HttpStatus.BAD_REQUEST.value());
//        responseBody.put("status", "Failed");
//        responseBody.put("exception", "MethodArgumentNotValidException");
//        responseBody.put("errorType", "Invalid or Missing Input");
//        responseBody.put("errors", errors); // show all errors
//        return new ResponseEntity<>(responseBody, HttpStatus.BAD_REQUEST);
//
//    }
}