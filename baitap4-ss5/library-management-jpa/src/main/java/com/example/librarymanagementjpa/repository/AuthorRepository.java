
package com.example.librarymanagementjpa.repository;

import com.example.librarymanagementjpa.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AuthorRepository
        extends JpaRepository<Author, Long> {

    List<Author> findByName(String name);

    List<Author> findByEmail(String email);

    List<Author> findByNameAndEmail(String name, String email);

    List<Author> findByNameOrEmail(String name, String email);

    List<Author> findByNameContaining(String keyword);

    List<Author> findByNameStartingWith(String prefix);

    List<Author> findByNameEndingWith(String suffix);

    List<Author> findAllByOrderByNameAsc();

    List<Author> findAllByOrderByNameDesc();

    List<Author> findByNameIgnoreCase(String name);

    boolean existsByName(String name);
}
