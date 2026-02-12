package com.miniproject.librarysystem.controller;

import com.miniproject.librarysystem.dto.*;
import com.miniproject.librarysystem.model.Book;
import com.miniproject.librarysystem.service.BookService;
import com.miniproject.librarysystem.service.IBookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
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
    private final IBookService bookService;
    public BookController(IBookService bookService) {
        this.bookService = bookService;
    }

    /* GET /api/books?title=&author=&year= */
    @Operation(summary = "Get books by filter")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved filtered list of books",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookListOutputDto.class))
    )
    @GetMapping
    public ResponseEntity<List<BookListOutputDto>> getBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String genre
    ) {
        return ResponseEntity.ok(bookService.getBooks(title, author, genre));
    }

    /* GET /api/books/paged?title=&author=&genre=&page=0 */
    @Operation(summary = "Get books with pagination (10 per page)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved paged list of books",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookListOutputDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid page number",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/paged")
    public ResponseEntity<Page<BookListOutputDto>> getBooksPaged(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String genre,
            @RequestParam(defaultValue = "0") int page
    ) {
        Page<BookListOutputDto> result = bookService.getBooksPaged(title, author, genre, page);
        return ResponseEntity.ok(result);
    }

    /* GET /api/books/{id} */
    @Operation(summary = "Get a book by ID")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved book",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookOutputDto.class))
    )
    @GetMapping("/{id}")
    public ResponseEntity<BookOutputDto> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBook(id)); // will throw exception if not found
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
        // Process add book
        BookAddOutputDto result = bookService.addBook(input);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);

    }

    /* PUT /api/books/{id} */
    @Operation(summary = "Update a book by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully updated book",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookOutputDto.class))),
            @ApiResponse(responseCode = "404", description = "Book not found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<BookOutputDto> updateBook(@PathVariable Long id, @Validated @RequestBody BookUpdateInputDto input) {
        BookOutputDto result = bookService.updateBook(id, input);
        return ResponseEntity.ok(result);
    }
}
