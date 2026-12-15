package com.example.loginauth.service;

import com.example.loginauth.dto.RegistrationForm;
import com.example.loginauth.entity.User;
import com.example.loginauth.repository.UserRepository;
import java.util.Locale;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(RegistrationForm form) {
        String email = form.getEmail().trim().toLowerCase(Locale.ROOT);
        String username = form.getUsername().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateRegistrationException("email", "That email address is already registered.");
        }

        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new DuplicateRegistrationException("username", "That username is already taken.");
        }

        User user = new User();
        user.setFullName(form.getFullName().trim());
        user.setEmail(email);
        user.setUsername(username);
        user.setPasswordHash(passwordEncoder.encode(form.getPassword()));

        return userRepository.save(user);
    }
}
