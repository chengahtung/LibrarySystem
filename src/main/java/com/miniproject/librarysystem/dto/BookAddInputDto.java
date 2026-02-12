package com.miniproject.librarysystem.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public class BookAddInputDto {

    @Schema(description = "Book title", example = "Pirates of the Caribbean")
    @NotBlank(message = "Title is required")
    private String title;

    @Schema(description = "Book author", example = "Jack Sparrow")
    @NotBlank(message = "Author is required")
    private String author;

    @Schema(description = "Book genre", example = "Pirates")
    private String genre;


    // Getters & setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title == null ? null : title.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author == null ? null : author.trim();
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre == null ? null : genre.trim();
    }

    @Override
    public String toString() {
        return "BookAddInputDto{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                '}';
    }
}
