//package com.miniproject.librarysystem.controller;
//
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.miniproject.librarysystem.dto.BookAddInputDto;
//import com.miniproject.librarysystem.dto.BookAddOutputDto;
//import com.miniproject.librarysystem.dto.BookListOutputDto;
//import com.miniproject.librarysystem.model.Book;
//import com.miniproject.librarysystem.service.BookService;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.ResultMatcher;
//
//import java.time.Instant;
//import java.util.Arrays;
//import java.util.List;
//
//import static org.hamcrest.Matchers.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//
//@WebMvcTest(BookController.class)
//class BookControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private BookService bookService;
//
//    private Book testBook1;
//    private Book testBook2;
//
//    private final ObjectMapper objectMapper = new ObjectMapper();
//
//    @BeforeEach
//    void setUp() {
//        testBook1 = new Book();
//        testBook1.setTitle("BookTesting1");
//        testBook1.setAuthor("BookControllerTest1");
//        testBook1.setGenre("TestGenre1");
//
//        testBook2 = new Book();
//        testBook2.setTitle("BookTesting2");
//        testBook2.setAuthor("BookControllerTest2");
//        testBook2.setGenre("TestGenre2");
//    }
//
//    @Test
//    void getAllBooks_shouldReturnAllBooks() throws Exception {
//        // Arrange
//        List<BookListOutputDto> mockBooks = Arrays.asList(
//                new BookListOutputDto(testBook1),
//                new BookListOutputDto(testBook2)
//        );
//
//        Mockito.when(bookService.getAllBooks()).thenReturn(mockBooks);
//        // Act & Assert
//        mockMvc.perform(get("/api/books"))
//                .andExpect(status().isOk()) // 200
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.size()", is(2)))
//                .andExpect(jsonPath("$", hasSize(2))) // for array
//                .andExpect(jsonPath("$[0].title", is("BookTesting1")))
//                .andExpect(jsonPath("$[1].title", is("BookTesting2")))
//                .andExpect(jsonPath("$[0].genre", is("TestGenre1")))
//                .andExpect(jsonPath("$[1].genre", is("TestGenre2")));
//    }
//
//    @Test
//    void addBook_shouldReturnCreatedBook() throws Exception {
//        // set inputDto
//        BookAddInputDto inputDto = new BookAddInputDto();
//        inputDto.setTitle("BookTesting");
//        inputDto.setAuthor("BookControllerTest");
//        inputDto.setGenre("TestGenre");
//
//        // set output
//        Book mockBook = new Book();
//        mockBook.setTitle("BookTesting");
//        mockBook.setAuthor("BookControllerTest");
//        mockBook.setGenre("TestGenre");
//
//        // Arrange — output DTO
//        BookAddOutputDto mockOutput = new BookAddOutputDto(mockBook);
//        mockOutput.setStatus("success");
//        mockOutput.setMessage("New Book added successfully.");
//
//        // When + Then
//        Mockito.when(bookService.addBook(any(BookAddInputDto.class))).thenReturn(mockOutput);
//
//        // Act + Assert
//        mockMvc.perform(post("/api/books/add")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(inputDto)))
//                .andExpect(status().isCreated()) // 201
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.status").value("success"))
//                .andExpect(jsonPath("$.message").value("New Book added successfully."))
//                .andExpect(jsonPath("$.title").value("BookTesting"))
//                .andExpect(jsonPath("$.author").value("BookControllerTest"))
//                .andExpect(jsonPath("$.genre").value("TestGenre"));
//    }
//
//    @Test
//    void addBook_shouldReturnBadRequest_whenMissingTitle() throws Exception {
//        // set missing title
//        BookAddInputDto inputDto = new BookAddInputDto();
//        inputDto.setAuthor("BookControllerTest");
//        inputDto.setGenre("TestGenre");
//
//        // Act & Assert
//        mockMvc.perform(post("/api/books/add")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(inputDto)))
//                .andExpect(status().isBadRequest()) // 400
//                .andExpect(jsonPath("$.errors.title").value("Title is required"));
////                .andExpect(content().string(containsString("Title is required")));
//    }
//
//    @Test
//    void addBook_shouldReturnBadRequest_whenMissingAuthor() throws Exception {
//        // set missing title
//        BookAddInputDto inputDto = new BookAddInputDto();
//        inputDto.setTitle("BookTesting");
//        inputDto.setGenre("TestGenre");
//
//        // Act & Assert
//        mockMvc.perform(post("/api/books/add")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(inputDto)))
//                .andExpect(status().isBadRequest()) // 400
//                .andExpect(content().string(containsString("Author is required")));
//
//    }
//
//    @Test
//    void addBook_shouldReturnBadRequest_whenMissingAuthorAndTitle() throws Exception {
//        // set missing title and author
//        BookAddInputDto inputDto = new BookAddInputDto();
//        inputDto.setGenre("TestGenre");
//
//        // Act & Assert
//        mockMvc.perform(post("/api/books/add")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(inputDto)))
//                .andExpect(status().isBadRequest())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.errorMessage").value("Invalid or Missing Input"))
//                .andExpect(jsonPath("$.statusCode").value(400))
//                .andExpect(jsonPath("$.status").value("Failed"))
//                .andExpect(jsonPath("$.exception").value("MethodArgumentNotValidException"))
//                .andExpect(jsonPath("$.errors.title").value("Title is required"))
//                .andExpect(jsonPath("$.errors.author").value("Author is required"));
//    }
//}