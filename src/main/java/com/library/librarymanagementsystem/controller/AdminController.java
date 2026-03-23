package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.entity.Author;
import com.library.librarymanagementsystem.entity.Book;
import com.library.librarymanagementsystem.entity.User;
import com.library.librarymanagementsystem.service.AuthorService;
import com.library.librarymanagementsystem.service.BookService;
import com.library.librarymanagementsystem.service.IssueRecordService;
import com.library.librarymanagementsystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final AuthorService authorService;
    private final BookService bookService;
    private final UserService userService;
    private final IssueRecordService issueRecordService;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin-dashboard";
    }

    @GetMapping("/authors")
    public String authors(Model model) {
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("author", new Author());
        return "authors";
    }

    @PostMapping("/authors/save")
    public String saveAuthor(@ModelAttribute Author author) {
        authorService.saveAuthor(author);
        return "redirect:/admin/authors";
    }

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("book", new Book());
        return "books";
    }

    @PostMapping("/books/save")
    public String saveBook(@ModelAttribute Book book, @RequestParam Long authorId) {
        book.setAuthor(authorService.getAuthorById(authorId));
        if (book.getAvailableCopies() == null) {
            book.setAvailableCopies(book.getQuantity());
        }
        bookService.saveBook(book);
        return "redirect:/admin/books";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @GetMapping("/issue")
    public String issuePage(Model model) {
        model.addAttribute("books", bookService.getAvailableBooks());
        model.addAttribute("users", userService.getAllUsers());
        return "issue-book";
    }

    @PostMapping("/issue")
    public String issueBook(@RequestParam Long bookId, @RequestParam Long userId) {
        Book book = bookService.getBookById(bookId);
        User user = userService.getUserById(userId);
        issueRecordService.issueBook(book, user);
        return "redirect:/admin/issued-books";
    }

    @GetMapping("/issued-books")
    public String issuedBooks(Model model) {
        model.addAttribute("records", issueRecordService.getAllRecords());
        return "issued-books";
    }

    @PostMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {
        issueRecordService.returnBook(id);
        return "redirect:/admin/issued-books";
    }
}