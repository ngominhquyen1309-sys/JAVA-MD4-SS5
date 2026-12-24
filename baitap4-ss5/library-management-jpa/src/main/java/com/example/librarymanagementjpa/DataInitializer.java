package com.example.librarymanagementjpa;

import com.example.librarymanagementjpa.entity.Book;
import com.example.librarymanagementjpa.entity.Category;
import com.example.librarymanagementjpa.repository.BookRepository;
import com.example.librarymanagementjpa.repository.CategoryRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;

    public DataInitializer(BookRepository bookRepository,
                           CategoryRepository categoryRepository) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {

        System.out.println("=== START DATA INITIALIZER ===");

        // 1. Tìm Programming, nếu chưa có thì tạo mới
        Category category1 = categoryRepository
                .findByCategoryName("Programming")
                .orElseGet(() -> categoryRepository.save(
                        new Category("Programming")
                ));

        // 2. Tìm Technology, nếu chưa có thì tạo mới
        Category category2 = categoryRepository
                .findByCategoryName("Technology")
                .orElseGet(() -> categoryRepository.save(
                        new Category("Technology")
                ));

        // 3. Tìm Book có ID = 3
        Book book = bookRepository.findById(3L)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        // 4. Chỉ thêm Category nếu Book chưa có Category đó
        if (!book.getCategories().contains(category1)) {
            book.getCategories().add(category1);
        }

        if (!book.getCategories().contains(category2)) {
            book.getCategories().add(category2);
        }

        // 5. Lưu Book
        bookRepository.save(book);

        System.out.println("Book saved successfully!");
        System.out.println("=== END DATA INITIALIZER ===");
    }
}