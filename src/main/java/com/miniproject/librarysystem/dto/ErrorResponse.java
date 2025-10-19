package com.miniproject.librarysystem.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.sql.Timestamp;
import java.util.Map;

public class ErrorResponse {
    @Schema(description = "Response status", example = "Failed")
    private String status;
    @Schema(description = "HTTP status code", example = "400")
    private int statusCode;
    @Schema(description = "Error message", example = "Invalid input")
    private String errorMessage;
    @Schema(description = "Validation errors",  example = "{ \"title\": \"Title is required.\", \"author\": \"Author is required.\", \"additionalProp3\": \"string\" }")
    private Map<String, String> errors;
    @Schema(description = "Exception type", example = "MethodArgumentNotValidException")
    private String exception;
    @Schema(description = "Error timestamp")
    private Timestamp timestamp;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, String> errors) {
        this.errors = errors;
    }

    public String getException() {
        return exception;
    }

    public void setException(String exception) {
        this.exception = exception;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }
}