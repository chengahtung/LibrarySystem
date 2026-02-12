package com.miniproject.librarysystem.service;

import com.miniproject.librarysystem.dto.BookAddInputDto;
import com.miniproject.librarysystem.dto.BookAddOutputDto;
import com.miniproject.librarysystem.dto.BookListOutputDto;
import com.miniproject.librarysystem.dto.BookOutputDto;
import com.miniproject.librarysystem.dto.BookUpdateInputDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IBookService {

    List<BookListOutputDto> getAllBooks();

    BookOutputDto getBook(Long id);

    List<BookListOutputDto> getBooks(String title, String author, String genre);

    BookAddOutputDto addBook(BookAddInputDto input);

    BookOutputDto updateBook(Long id, BookUpdateInputDto input);

    Page<BookListOutputDto> getBooksPaged(String title, String author, String genre, int page);
}