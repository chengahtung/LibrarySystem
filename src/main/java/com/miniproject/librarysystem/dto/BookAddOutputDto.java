package com.miniproject.librarysystem.dto;

import com.miniproject.librarysystem.common.BookInfo;
import com.miniproject.librarysystem.model.Book;
import io.swagger.v3.oas.annotations.media.Schema;

public class BookAddOutputDto implements BookInfo {

    @Schema(description = "Status of operation", example = "success")
    private String status;

    @Schema(description = "Operation message", example = "Book added successfully")
    private String message;

    private Book book;

    @Schema(description = "Book details", example = "Book{id=3, title='Pirates of the carribean', author='Jack Sparrow', genre='Horror', createdAt=2025-08-08 03:01:02.6902152, updatedAt=2025-08-08 03:01:02.6902152}")
    private String details;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    // Books Info variables
    @Override
    public Long getId() {
        return book.getId();
    }
    @Override
    public String getTitle() {
        return book.getTitle();
    }
    @Override
    public String getAuthor() {
        return book.getAuthor();
    }
    @Override
    public String getGenre() {
        return book.getGenre();
    }

    public BookAddOutputDto(Book newBook) {
        this.book = newBook;
        this.details = book.toString();
    }

    @Override
    public String toString() {
        return this.book.toString();
    }

}
