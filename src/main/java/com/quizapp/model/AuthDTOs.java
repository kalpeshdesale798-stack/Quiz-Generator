package com.quizapp.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Data Transfer Objects for authentication requests and responses.
 */
public class AuthDTOs {

    public static class LoginRequest {
        @Email(message = "Valid email required")
        @NotBlank(message = "Email is required")
        private String email;

        @NotBlank(message = "Password is required")
        private String password;

        public LoginRequest() {}
        public LoginRequest(String email, String password) { this.email = email; this.password = password; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class RegisterRequest {
        @NotBlank(message = "Name is required")
        private String name;

        @Email(message = "Valid email required")
        @NotBlank(message = "Email is required")
        private String email;

        @NotBlank(message = "Password is required")
        private String password;

        @NotBlank(message = "Role is required")
        private String role;

        public RegisterRequest() {}
        public RegisterRequest(String name, String email, String password, String role) {
            this.name = name; this.email = email; this.password = password; this.role = role;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }

    public static class UpdateRequest {
        private String id;
        @NotBlank(message = "Name is required")
        private String name;
        @Email(message = "Valid email required")
        @NotBlank(message = "Email is required")
        private String email;

        public UpdateRequest() {}
        public UpdateRequest(String id, String name, String email) {
            this.id = id; this.name = name; this.email = email;
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class AuthResponse {
        private String id;
        private String name;
        private String email;
        private String role;
        private String message;

        public AuthResponse() {}
        public AuthResponse(String id, String name, String email, String role, String message) {
            this.id = id; this.name = name; this.email = email; this.role = role; this.message = message;
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }

    public static class ErrorResponse {
        private String message;
        private int status;

        public ErrorResponse() {}
        public ErrorResponse(String message, int status) { this.message = message; this.status = status; }

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public int getStatus() { return status; }
        public void setStatus(int status) { this.status = status; }
    }
}
