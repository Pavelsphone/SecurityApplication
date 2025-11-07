package com.product.start.security.service;

import com.product.start.security.model.User;
import com.product.start.security.model.Role;
import com.product.start.security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void save(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // По умолчанию все новые пользователи - читатели
        user.setRole(Role.READER);
        userRepository.save(user);
    }

    public void saveLibrarian(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.LIBRARIAN);
        userRepository.save(user);
    }
}


