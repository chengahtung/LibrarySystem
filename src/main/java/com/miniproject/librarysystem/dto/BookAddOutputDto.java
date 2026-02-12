package com.miniproject.librarysystem.dto;

import com.miniproject.librarysystem.model.Book;
import io.swagger.v3.oas.annotations.media.Schema;

public class BookAddOutputDto {

    @Schema(description = "Status of operation", example = "SUCCESS")
    private ResponseStatus status;

    @Schema(description = "Operation message", example = "Book added successfully")
    private String message;

    @Schema(description = "The added book's details")
    private BookOutputDto details;

    public BookAddOutputDto() {
    }

    public BookAddOutputDto(Book newBook) {
        this.details = new BookOutputDto(newBook);
    }

    // ================= Getters & Setters =================

    public ResponseStatus getStatus() {
        return status;
    }

    public void setStatus(ResponseStatus status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public BookOutputDto getDetails() {
        return details;
    }

    public void setDetails(BookOutputDto details) {
        this.details = details;
    }

    @Override
    public String toString() {
        return "BookAddOutputDto{" +
                "status='" + status + '\'' +
                ", message='" + message + '\'' +
                ", details=" + details +
                '}';
    }
}
