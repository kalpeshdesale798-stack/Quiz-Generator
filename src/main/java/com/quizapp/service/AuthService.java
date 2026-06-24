package com.quizapp.service;

import com.quizapp.model.AuthDTOs;
import com.quizapp.model.User;
import com.quizapp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * AuthService — handles user registration and login logic.
 */
@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private final UserRepository userRepository;
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ── Register ───────────────────────────────────────────
    public AuthDTOs.AuthResponse register(AuthDTOs.RegisterRequest request) {
        log.info("Register attempt for email: {}", request.getEmail());

        // Validate role
        String role = request.getRole().toUpperCase();
        if (!role.equals("STUDENT") && !role.equals("TEACHER")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Role must be STUDENT or TEACHER");
        }

        // Check for duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Email already registered. Please login.");
        }

        User user = new User();
        user.setName(request.getName().trim());
        user.setEmail(request.getEmail().toLowerCase().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);

        User saved = userRepository.save(user);
        log.info("New user registered: {} ({})", saved.getEmail(), saved.getRole());

        return new AuthDTOs.AuthResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getRole(),
                "Registration successful"
        );
    }

    // ── Login ──────────────────────────────────────────────
    public AuthDTOs.AuthResponse login(AuthDTOs.LoginRequest request) {
        log.info("Login attempt for email: {}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail().toLowerCase().trim())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                        "Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            // Also check if they were using plaintext passwords before we introduced bcrypt
            if (!user.getPassword().equals(request.getPassword())) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                        "Invalid email or password");
            } else {
                // Migrate to bcrypt on successful plaintext login
                user.setPassword(passwordEncoder.encode(request.getPassword()));
                userRepository.save(user);
            }
        }

        log.info("Login successful: {} ({})", user.getEmail(), user.getRole());

        return new AuthDTOs.AuthResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                "Login successful"
        );
    }

    // ── Update Profile ─────────────────────────────────────────
    public AuthDTOs.AuthResponse update(AuthDTOs.UpdateRequest request) {
        log.info("Update attempt for user id: {}", request.getId());

        User user = userRepository.findById(request.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User not found"));

        if (!user.getEmail().equalsIgnoreCase(request.getEmail()) && userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Email already in use.");
        }

        user.setName(request.getName().trim());
        user.setEmail(request.getEmail().toLowerCase().trim());
        
        User saved = userRepository.save(user);
        log.info("User {} updated profile success", saved.getEmail());

        return new AuthDTOs.AuthResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getRole(),
                "Profile updated successfully"
        );
    }
}
