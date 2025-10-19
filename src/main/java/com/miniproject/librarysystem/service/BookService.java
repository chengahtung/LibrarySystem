package com.miniproject.librarysystem.service;

import com.miniproject.librarysystem.dto.BookAddInputDto;
import com.miniproject.librarysystem.dto.BookAddOutputDto;
import com.miniproject.librarysystem.dto.BookListOutputDto;
import com.miniproject.librarysystem.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final Map<Long, Book> bookStore;
    private final AtomicLong idGenerator;
//    private Map<Long, Book> bookStore;
//    private AtomicLong idGenerator;


    public BookService(Map<Long, Book> bookStore, AtomicLong idGenerator) {
        this.bookStore = bookStore;
        this.idGenerator = idGenerator;
        // Initialize 2 books for testing
        addBook(new Book("Book 1", "Author 1"));
        addBook(new Book("Book 2", "Author 2"));
    }


    // Get all books
    public List<BookListOutputDto> getAllBooks() {
        return bookStore.values().stream()
                .map(BookListOutputDto::new)
                .collect(Collectors.toList());
    }

    // Get a book by id
    public Optional<Book> getBook(Long id) {
        return Optional.ofNullable(bookStore.get(id));
    }

    // Add a new book
    public Book addBook(Book book) {
        long id = idGenerator.incrementAndGet();
        book.setId(id);
        bookStore.put(id, book);
        return book;
    }

    public BookAddOutputDto addBook(BookAddInputDto input) {

        // Validation // Not required
//        if (input.getTitle() == null || input.getTitle().trim().isEmpty()) {
//            throw new IllegalArgumentException("Title is required");
//        }
//        if (input.getAuthor() == null || input.getAuthor().trim().isEmpty()) {
//            throw new IllegalArgumentException("Author is required");
//        }

        // Default genre to "N/A" if not provided or empty
        String genre = (input.getGenre() == null || input.getGenre().trim().isEmpty()) ? "N/A" : input.getGenre().trim();

        // setting up new book
        Book newBook = new Book();
        newBook.setTitle(input.getTitle());
        newBook.setAuthor(input.getAuthor());
        newBook.setGenre(genre);
        newBook.setCreatedAt(Timestamp.from(Instant.now()));
        newBook.setUpdatedAt(Timestamp.from(Instant.now()));
        addBook(newBook);   // add new book to bookStore

        // Prepare response DTO
        BookAddOutputDto output = new BookAddOutputDto(newBook);
        output.setStatus("success");
        output.setMessage("New Book added successfully.");
        return output;
    }
}
