package com.miniproject.librarysystem.dto;

import com.miniproject.librarysystem.model.Book;

public class BookListOutputDto {
    private Long id;
    private String title;
    private String author;
    private String genre;

//    public BookListOutputDto(String title, String author, String genre) {
//        this.title = title;
//        this.author = author;
//        this.genre = genre;
//    }

    // getters and setters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }



    public BookListOutputDto(Book book) {
        this.id = book.getId();
        this.title = book.getTitle();
        this.author = book.getAuthor();
        this.genre = book.getGenre();
    }
}