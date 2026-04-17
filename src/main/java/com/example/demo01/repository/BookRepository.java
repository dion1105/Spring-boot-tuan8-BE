package com.example.demo01.repository;

import com.example.demo01.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findById(Long id);
    void deleteBookById(Long id);
    List<Book> findByTitle(String title);
    List<Book> findBookByAuthorContaining(String author);
    List<Book> findBookByCategory(String category);
    List<Book> findByTitleContainingOrAuthorContainingOrCategoryContaining(
            String title, String author, String category
    );
}
