
package com.example.librarymanagementjpa.repository;

import com.example.librarymanagementjpa.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // 1. Tìm sách theo tiêu đề có chứa từ khóa
    List<Book> findByTitleContaining(String keyword);

    // 2. Tìm sách có giá cao hơn giá trung bình
    @Query("SELECT b FROM Book b WHERE b.price > (SELECT AVG(b2.price) FROM Book b2)")
    List<Book> findBooksWithPriceHigherThanAverage();

    // 3. Thống kê số sách theo tác giả
    @Query(value = """
            SELECT
                a.id,
                a.name,
                COUNT(b.id) AS bookCount
            FROM author a
            LEFT JOIN book b ON a.id = b.author_id
            GROUP BY a.id, a.name
            """, nativeQuery = true)
    List<Object[]> countBooksByAuthor();
}
