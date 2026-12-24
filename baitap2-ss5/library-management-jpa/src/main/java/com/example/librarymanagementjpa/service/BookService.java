package com.example.librarymanagementjpa.service;

import com.example.librarymanagementjpa.dto.BookRequest;
import com.example.librarymanagementjpa.entity.Author;
import com.example.librarymanagementjpa.entity.Book;
import com.example.librarymanagementjpa.repository.AuthorRepository;
import com.example.librarymanagementjpa.repository.BookRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository,
                       AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public Book createBook(BookRequest request) {

        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Tác giả không tồn tại"
                ));

        Book book = new Book(request.getTitle(), request.getPrice());

        book.setAuthor(author);

        return bookRepository.save(book);
    }

    // Lấy danh sách tất cả sách
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Lấy thông tin sách theo ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Không tìm thấy sách"
                ));
    }
}