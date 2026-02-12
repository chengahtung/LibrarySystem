package com.miniproject.librarysystem.service;

import com.miniproject.librarysystem.dto.*;
import com.miniproject.librarysystem.exception.BookNotFoundException;
import com.miniproject.librarysystem.model.Book;
import com.miniproject.librarysystem.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
@Transactional
public class BookService implements IBookService {

    private static final Logger log = LoggerFactory.getLogger(BookService.class);

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookListOutputDto> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(BookListOutputDto::new)
                .collect(Collectors.toList());
    }

    // Get book by ID
    @Override
    @Transactional(readOnly = true)
    public BookOutputDto getBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Book not found for id={}", id);
                    return new BookNotFoundException(id);
                });
        return new BookOutputDto(book);
    }

    // Get all books with optional filters
    @Override
    @Transactional(readOnly = true)
    public List<BookListOutputDto> getBooks(String title, String author, String genre) {
        return bookRepository.findByFilters(title, author, genre)
                .stream()
                .map(BookListOutputDto::new)
                .collect(Collectors.toList());
    }

    // Add a book
    @Override
    @Transactional
    public BookAddOutputDto addBook(BookAddInputDto input) {
        Book book = createBookFromInput(input);
        Book savedBook = bookRepository.save(book);

        log.info("New book added: id={}, title='{}', author='{}'",
                savedBook.getId(), savedBook.getTitle(), savedBook.getAuthor());

        BookAddOutputDto output = new BookAddOutputDto(savedBook);
        output.setStatus(ResponseStatus.SUCCESS);
        output.setMessage("New Book added successfully.");
        return output;
    }

    // Update a book
    @Override
    @Transactional
    public BookOutputDto updateBook(Long id, BookUpdateInputDto input) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Book not found for update with id={}", id);
                    return new BookNotFoundException(id);
                });

        // Update fields if provided
        if (input.getTitle() != null && !input.getTitle().isBlank()) {
            existingBook.setTitle(input.getTitle());
        }
        if (input.getAuthor() != null && !input.getAuthor().isBlank()) {
            existingBook.setAuthor(input.getAuthor());
        }
        if (input.getGenre() != null && !input.getGenre().isBlank()) {
            existingBook.setGenre(normalizeGenre(input.getGenre()));
        }

        existingBook.setUpdatedAt(Instant.now());
        
        Book updatedBook = bookRepository.save(existingBook);
        
        log.info("Book updated: id={}, title='{}', author='{}'",
                updatedBook.getId(), updatedBook.getTitle(), updatedBook.getAuthor());

        return new BookOutputDto(updatedBook);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookListOutputDto> getBooksPaged(String title, String author, String genre, int page) {
        Pageable pageable = PageRequest.of(page, 10); // 10 records per page
        Page<Book> pagedBooks = bookRepository.findByFiltersWithPagination(title, author, genre, pageable);
        return pagedBooks.map(BookListOutputDto::new);
    }


    private Book createBookFromInput(BookAddInputDto input) {
        Book book = new Book();
        book.setTitle(input.getTitle());
        book.setAuthor(input.getAuthor());
        book.setGenre(normalizeGenre(input.getGenre()));

        Instant now = Instant.now();
        book.setCreatedAt(now);
        book.setUpdatedAt(now);

        return book;
    }

    private String normalizeGenre(String genre) {
        return (genre == null || genre.isBlank()) ? "N/A" : genre.trim();
    }
}
