package com.quizapp.controller;

import com.quizapp.model.Attempt;
import com.quizapp.service.AttemptService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * AttemptController — handles /api/attempts/* endpoints.
 */
@RestController
@RequestMapping("/api/attempts")
public class AttemptController {

    private final AttemptService attemptService;

    public AttemptController(AttemptService attemptService) {
        this.attemptService = attemptService;
    }

    /** POST /api/attempts — submit attempt */
    @PostMapping
    public ResponseEntity<Attempt> submitAttempt(@RequestBody Attempt attempt) {
        Attempt saved = attemptService.submitAttempt(attempt);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /** GET /api/attempts — all attempts (teacher analytics) */
    @GetMapping
    public ResponseEntity<List<Attempt>> getAllAttempts() {
        return ResponseEntity.ok(attemptService.getAllAttempts());
    }

    /** GET /api/attempts/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<Attempt> getAttemptById(@PathVariable String id) {
        return ResponseEntity.ok(attemptService.getAttemptById(id));
    }

    /** GET /api/attempts/student/{studentId} */
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Attempt>> getByStudent(@PathVariable String studentId) {
        return ResponseEntity.ok(attemptService.getAttemptsByStudent(studentId));
    }

    /** GET /api/attempts/quiz/{quizId} */
    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<Attempt>> getByQuiz(@PathVariable String quizId) {
        return ResponseEntity.ok(attemptService.getAttemptsByQuiz(quizId));
    }
}
