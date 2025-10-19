package com.miniproject.librarysystem.dto;

import com.miniproject.librarysystem.common.BookInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookAddInputDto implements BookInfo {

    @Schema(description = "Input title", example = "Pirates of the Caribbean")
    @NotBlank(message = "Title is required")
    private String title;

    @Schema(description = "Input author", example = "Jack Sparrow")
    @NotBlank(message = "Author is required")
    private String author;

    @Schema(description = "Input genre", example = "Pirates")
    private String genre;

    @Override
    public Long getId() {
        return 0L;
    }
    @Override
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title == null ? null : title.trim();
    }
    @Override
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author == null ? null : author.trim();
    }
    @Override
    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre == null ? null : genre.trim();
    }

    // get all fields
    public String toString() {
        return "AddBookInputDto{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                '}';
    }
}
