package com.miniproject.librarysystem.exception;

import com.miniproject.librarysystem.dto.ErrorResponse;
import com.miniproject.librarysystem.dto.ResponseStatus;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Spring @Valid error handling
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleInputErrors(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ErrorResponse errorResponse = new ErrorResponse();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        errorResponse.setStatus(ResponseStatus.FAILED);
        errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value()); // 400
        errorResponse.setErrorMessage("Invalid or Missing Input");
        errorResponse.setErrors(errors); // show all errors
        errorResponse.setException("MethodArgumentNotValidException");
        errorResponse.setTimestamp(Instant.now());
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBookNotFound(BookNotFoundException ex) {

        ErrorResponse errorResponse = new ErrorResponse();

        errorResponse.setStatus(ResponseStatus.FAILED);
        errorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());  // 404
        errorResponse.setErrorMessage(ex.getMessage());             // "Book with id X not found"
        errorResponse.setErrors(null);                              // no field-level errors in this case
        errorResponse.setException("BookNotFoundException");
        errorResponse.setTimestamp(Instant.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolation(
            DataIntegrityViolationException ex) {

        ErrorResponse errorResponse = new ErrorResponse();

        errorResponse.setStatus(ResponseStatus.FAILED);
        errorResponse.setStatusCode(HttpStatus.CONFLICT.value());               // 409
        errorResponse.setErrorMessage("Database constraint violation");
        errorResponse.setErrors(null);
        errorResponse.setException(ex.getClass().getSimpleName());
        errorResponse.setTimestamp(Instant.now());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseError(DataAccessException ex) {

        ErrorResponse errorResponse = new ErrorResponse();

        errorResponse.setStatus(ResponseStatus.FAILED);
        errorResponse.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value()); // 500
        errorResponse.setErrorMessage("Database error occurred");
        errorResponse.setErrors(null);
        errorResponse.setException(ex.getClass().getSimpleName());
        errorResponse.setTimestamp(Instant.now());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(ExternalApiException.class)
    public ResponseEntity<ErrorResponse> handleExternalApiException(
            ExternalApiException ex) {

        ErrorResponse errorResponse = new ErrorResponse();

        errorResponse.setStatus(ResponseStatus.FAILED);
        errorResponse.setStatusCode(HttpStatus.SERVICE_UNAVAILABLE.value()); // 503
        errorResponse.setErrorMessage(ex.getMessage());                       // "Customer service unavailable"
        errorResponse.setErrors(null);
        errorResponse.setException(ex.getClass().getSimpleName());
        errorResponse.setTimestamp(Instant.now());

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(errorResponse);
    }

    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<ErrorResponse> handleWebClientResponseException(
            WebClientResponseException ex) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setStatus(ResponseStatus.FAILED);
        errorResponse.setStatusCode(ex.getStatusCode().value());
        errorResponse.setErrorMessage(ex.getMessage());
        errorResponse.setException(ex.getClass().getSimpleName());
        errorResponse.setTimestamp(Instant.now());

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(errorResponse);
    }




}