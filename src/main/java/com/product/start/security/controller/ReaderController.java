package com.product.start.security.controller;

import com.product.start.security.model.Loan;
import com.product.start.security.service.BookService;
import com.product.start.security.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/reader")
@PreAuthorize("hasRole('READER')")
public class ReaderController {

    @Autowired
    private BookService bookService;

    @Autowired
    private LoanService loanService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("books", bookService.findAvailableBooks());
        return "reader/dashboard";
    }

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.findAvailableBooks());
        return "reader/books";
    }

    @GetMapping("/books/search")
    public String searchBooks(@RequestParam String title, Model model) {
        model.addAttribute("books", bookService.searchByTitle(title));
        return "reader/books";
    }

    @PostMapping("/books/loan/{id}")
    public String loanBook(@PathVariable Long id, Authentication authentication) {
        org.springframework.security.core.userdetails.User userDetails =
                (org.springframework.security.core.userdetails.User) authentication.getPrincipal();
        // Здесь должна быть логика получения пользователя из БД по userDetails
        // Для упрощения предположим, что у нас есть метод userService.findByUsername()
        return "redirect:/reader/dashboard";
    }

    @GetMapping("/loans")
    public String listLoans(Authentication authentication, Model model) {
        // Здесь должна быть логика получения текущего пользователя
        // model.addAttribute("loans", loanService.getUserLoans(currentUser));
        return "reader/loans";
    }

    @PostMapping("/loans/return/{bookId}")
    public String returnBook(@PathVariable Long bookId, Authentication authentication) {
        // Здесь должна быть логика получения текущего пользователя
        // loanService.returnBook(currentUser, bookId);
        return "redirect:/reader/loans";
    }
}

