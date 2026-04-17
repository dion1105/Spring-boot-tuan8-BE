package com.example.demo01.service;

import com.example.demo01.entity.Book;
import com.example.demo01.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> getAll() {
        return repo.findAll();
    }

    public Book getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Book save(Book book) {
        return repo.save(book);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Book> search(String keyword) {
        return repo.findByTitleContainingOrAuthorContainingOrCategoryContaining(
                keyword, keyword, keyword
        );
    }
}