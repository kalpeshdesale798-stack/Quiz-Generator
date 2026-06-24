package com.quizapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * College Quiz Generator System — Spring Boot Entry Point
 */
@SpringBootApplication
public class CollegeQuizApplication {

    public static void main(String[] args) {
        SpringApplication.run(CollegeQuizApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  QuizForge Backend started on :8080");
        System.out.println("========================================\n");
    }
}
