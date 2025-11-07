package com.product.start.security.service;

import com.product.start.security.model.Book;
import com.product.start.security.model.Loan;
import com.product.start.security.model.User;
import com.product.start.security.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private BookService bookService;

    public Loan loanBook(User user, Long bookId) {
        Book book = bookService.findById(bookId).orElse(null);
        if (book == null || !book.isAvailable()) {
            return null; // Книга недоступна
        }

        // Помечаем книгу как недоступную
        book.setAvailable(false);
        bookService.save(book);

        // Создаем запись об аренде
        Loan loan = new Loan(user, book);
        return loanRepository.save(loan);
    }

    public boolean returnBook(User user, Long bookId) {
        List<Loan> loans = loanRepository.findByUserAndBookId(user, bookId);
        if (loans.isEmpty()) {
            return false; // Нет такой аренды
        }

        // Помечаем книгу как доступную
        Book book = bookService.findById(bookId).orElse(null);
        if (book != null) {
            book.setAvailable(true);
            bookService.save(book);
        }

        // Удаляем запись об аренде
        loanRepository.deleteAll(loans);
        return true;
    }

    public List<Loan> getUserLoans(User user) {
        return loanRepository.findByUser(user);
    }
}

