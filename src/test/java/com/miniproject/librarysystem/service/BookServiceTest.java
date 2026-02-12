//package com.miniproject.librarysystem.service;
//
//import com.miniproject.librarysystem.dto.BookAddInputDto;
//import com.miniproject.librarysystem.dto.BookAddOutputDto;
//import com.miniproject.librarysystem.dto.BookListOutputDto;
//import com.miniproject.librarysystem.model.Book;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.concurrent.ConcurrentHashMap;
//import java.util.concurrent.atomic.AtomicLong;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class BookServiceTest {
//
//    private BookService bookService;
//    private BookAddInputDto testBookInput;
//
//    @BeforeEach
//    void setUp() {
//        bookService = new BookService(new ConcurrentHashMap<>(), new AtomicLong(0L));
//        testBookInput = new BookAddInputDto();
//        // valid input data
//        testBookInput.setTitle("BookTesting");
//        testBookInput.setAuthor("BookServiceTest");
//        testBookInput.setGenre("TestGenre");
//    }
//
//    @Test
//    void getAllBooks() {
//        List<BookListOutputDto> books = bookService.getAllBooks();
//        assertEquals(2, books.size()); // 2 books are added for testing purposes
//    }
//
//    @Test
//    void testAddBook() {
//        BookAddOutputDto output = bookService.addBook(testBookInput);
//
//        assertEquals("success", output.getStatus());
//        assertEquals("New Book added successfully.", output.getMessage());
//        assertEquals("BookTesting", output.getTitle());
//        assertEquals("BookServiceTest", output.getAuthor());
//        assertEquals("TestGenre", output.getGenre());
//    }
//
//    @Test
//    void testAddBook_shouldTrimLeadingAndTrailingWhitespace() {
//        testBookInput.setTitle(" BookTesting ");
//        testBookInput.setAuthor(" BookServiceTest ");
//        testBookInput.setGenre(" TestGenre ");
//        BookAddOutputDto output = bookService.addBook(testBookInput);
//
//        assertEquals("success", output.getStatus());
//        assertEquals("New Book added successfully.", output.getMessage());
//        assertEquals("BookTesting", output.getTitle(), "Title should be trimmed");
//        assertEquals("BookServiceTest", output.getAuthor(), "Author should be trimmed");
//        assertEquals("TestGenre", output.getGenre(), "Genre should be trimmed");
//    }
//
//    @Test   // id is auto-generated increment
//    void testAddBookIdIncrement_shouldIncrement() {
//        BookAddOutputDto output = bookService.addBook(testBookInput); // output response
//
//        assertEquals("success", output.getStatus());
//        assertEquals("New Book added successfully.", output.getMessage());
//        assertEquals(3L, output.getId()); // id is auto-generated // existing 2 books, so add 1 becomes id 3
//
//        // add one more book
//        output = bookService.addBook(testBookInput); // output response
//        assertEquals("success", output.getStatus());
//        assertEquals("New Book added successfully.", output.getMessage());
//        assertEquals(4L, output.getId()); // id is auto-generated // existing 3 books, so add 1 becomes id 4
//    }
//
//    @Test   // if genre is not empty, use Input genre (Genre is optional)
//    void addBookWithGenre_shouldUseInputGenre() {
//
//        testBookInput.setGenre("TestGenre"); // Explicitly set to filled
//
//        BookAddOutputDto output = bookService.addBook(testBookInput); // output response
//
//        assertEquals("success", output.getStatus());
//        assertEquals("New Book added successfully.", output.getMessage());
//        assertEquals("TestGenre", output.getGenre(), "Genre should be 'TestGenre'");
//    }
//
//    @Test   // if genre is empty, default to "N/A" (Genre is optional)
//    void addBookWithEmptyGenre_shouldDefaultToNA() {
//
//        testBookInput.setGenre(""); // Explicitly set to empty
//
//        BookAddOutputDto output = bookService.addBook(testBookInput); // output response
//
//        assertEquals("success", output.getStatus());
//        assertEquals("New Book added successfully.", output.getMessage());
//        assertEquals("N/A", output.getGenre(), "Genre should be 'N/A' if null");
//    }
//
//    @Test   // if genre is null, default to "N/A" (Genre is optional)
//    void addBookWithoutGenre_shouldDefaultToNA() {
//
//        testBookInput.setGenre(null); // Explicitly set to null
//
//        BookAddOutputDto output = bookService.addBook(testBookInput); // output response
//
//        assertEquals("success", output.getStatus());
//        assertEquals("New Book added successfully.", output.getMessage());
//        assertEquals("N/A", output.getGenre(), "Genre should be 'N/A' if empty");
//    }
//
//    // Handled via RestControllerAdvice
////    @Test   // should throw error if Title is null
////    void addBookWithoutTitle_shouldThrowError() {
////
////        testBookInput.setTitle(null); // Explicitly set to null
////
////        // Expect IllegalArgumentException
////        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
////            bookService.addBook(testBookInput);
////        });
////        assertEquals("Title is required", exception.getMessage());
////    }
//
//    // Handled via RestControllerAdvice
////    @Test   // should throw error if author is null
////    void addBookWithoutAuthor_shouldThrowError() {
////
////        testBookInput.setAuthor(null); // Explicitly set to null
////
////        // Expect IllegalArgumentException
////        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
////            bookService.addBook(testBookInput);
////        });
////        assertEquals("Author is required", exception.getMessage());
////    }
//
//    @Test   // test getAllBooks size
//    void getAllBooksAfterAdd_shouldGrowSize() {
//
//        bookService.addBook(testBookInput);
//
//        // Verify updated book list
//        List<BookListOutputDto> updatedBooks = bookService.getAllBooks();
//        assertEquals(3, updatedBooks.size(), "Book list should grow by 1");
//
//        // Verify the new book exists
//        boolean found = updatedBooks.stream()
//                .anyMatch(b -> "BookTesting".equals(b.getTitle()) && "BookServiceTest".equals(b.getAuthor()));
//
//        assertTrue(found, "New book should be present in the list");
//    }
//
//    @Test   // test add duplicate book
//    void addDuplicateBook_shouldStillSucceed() {
//
//        bookService.addBook(testBookInput);
//        bookService.addBook(testBookInput);
//
//        List<BookListOutputDto> books = bookService.getAllBooks();
//
//        long count = books.stream()
//                .filter(b -> "BookTesting".equals(b.getTitle()) && "BookServiceTest".equals(b.getAuthor()))
//                .count();
//
//        assertTrue(count >= 2, "Duplicates should be allowed unless explicitly handled");
//    }
//
//
//
//}