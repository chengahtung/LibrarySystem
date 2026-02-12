package com.miniproject.librarysystem.dto;

import com.miniproject.librarysystem.model.Book;

import java.time.Instant;

public class BookOutputDto {
    private Long id;
    private String title;
    private String author;
    private String genre;
    private Instant createdAt;
    private Instant updatedAt;

    // getters and setters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() { return author; }

    public String getGenre() {
        return genre;
    }

    public Instant getCreatedAt()  {return createdAt; }

    public Instant getUpdatedAt() { return updatedAt;}

    public BookOutputDto(Book book) {
        this.id = book.getId();
        this.title = book.getTitle();
        this.author = book.getAuthor();
        this.genre = book.getGenre();
        this.createdAt = book.getCreatedAt();
        this.updatedAt = book.getUpdatedAt();
    }
}