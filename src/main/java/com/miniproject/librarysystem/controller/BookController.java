package com.miniproject.librarysystem.controller;

import com.miniproject.librarysystem.dto.BookAddInputDto;
import com.miniproject.librarysystem.dto.BookAddOutputDto;
import com.miniproject.librarysystem.dto.BookListOutputDto;
import com.miniproject.librarysystem.dto.ErrorResponse;
import com.miniproject.librarysystem.model.Book;
import com.miniproject.librarysystem.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


@RestController
@RequestMapping("/api/books")
@Tag(name = "Book API", description = "Endpoints for managing books in memory")
public class BookController {

    private static final Logger log = LoggerFactory.getLogger(BookController.class);
//    private final BookService bookService;
    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /* GET /api/books/ */
    @Operation(summary = "Get all books")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list of books",
//            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Book.class)))
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookListOutputDto.class)))

    @GetMapping
    public ResponseEntity<List<BookListOutputDto>> getAllBooks() {
        log.info("Received request to list books");
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    /* POST /api/books/add */
    @Operation(summary = "Add a new book", description = "Processes the input using BookService")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Successfully added new Book",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookAddOutputDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping(value = "/add", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<BookAddOutputDto> addBook(@Validated @RequestBody BookAddInputDto input) {

        log.info("Received request to add book: {}", input.toString());
        // Process add book
        BookAddOutputDto result = bookService.addBook(input);
        log.info("Add book result: {}", result.toString());

        return ResponseEntity.status(HttpStatus.CREATED).body(result);

    }
}
