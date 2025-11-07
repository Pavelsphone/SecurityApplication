package com.product.start.security.repository;

import com.product.start.security.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAvailableTrue();
    List<Book> findByTitleContainingIgnoreCase(String title);
}

