package com.example.librarymanagementjpa.controller;

import com.example.librarymanagementjpa.dto.BookRequest;
import com.example.librarymanagementjpa.entity.Book;
import com.example.librarymanagementjpa.service.BookService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.example.librarymanagementjpa.repository.BookRepository;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final BookRepository bookRepository;

    public BookController(BookService bookService,
                          BookRepository bookRepository) {
        this.bookService = bookService;
        this.bookRepository = bookRepository;
    }

    // API tạo sách
    @PostMapping
    public Book createBook(@RequestBody BookRequest request) {
        return bookService.createBook(request);
    }

    // API lấy danh sách sách
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // API lấy chi tiết sách theo ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }


    @GetMapping("/searchByTitle")
    public List<Book> searchByTitle(@RequestParam String keyword) {
        return bookRepository.findByTitleContaining(keyword);
    }

    @GetMapping("/getBookHightPrice")
    public List<Book> getBookHightPrice() {
        return bookRepository.findBooksWithPriceHigherThanAverage();
    }

    @GetMapping("/statisticsByAuthor")
    public List<Object[]> statisticsByAuthor() {
        return bookRepository.countBooksByAuthor();
    }

}