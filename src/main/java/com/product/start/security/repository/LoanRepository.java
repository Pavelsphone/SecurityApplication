package com.product.start.security.repository;

import com.product.start.security.model.Loan;
import com.product.start.security.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByUser(User user);
    List<Loan> findByUserAndBookId(User user, Long bookId);
}

