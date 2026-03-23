package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.entity.User;
import com.library.librarymanagementsystem.service.BookService;
import com.library.librarymanagementsystem.service.IssueRecordService;
import com.library.librarymanagementsystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final BookService bookService;
    private final IssueRecordService issueRecordService;
    private final UserService userService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("books", bookService.getAvailableBooks());
        return "user-dashboard";
    }

    @GetMapping("/my-books")
    public String myBooks(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        model.addAttribute("records", issueRecordService.getRecordsByUser(user));
        return "issued-books";
    }
}