package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.entity.Book;
import com.library.librarymanagementsystem.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableCopiesGreaterThan(0);
    }

    public void saveBook(Book book) {
        if (book.getAvailableCopies() == null) {
            book.setAvailableCopies(book.getQuantity());
        }
        bookRepository.save(book);
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow();
    }

    public void updateBook(Book book) {
        bookRepository.save(book);
    }
}