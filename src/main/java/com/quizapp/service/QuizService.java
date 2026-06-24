package com.quizapp.service;

import com.quizapp.model.Quiz;
import com.quizapp.repository.QuizRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

/**
 * QuizService — all quiz business logic.
 */
@Service
public class QuizService {

    private static final Logger log = LoggerFactory.getLogger(QuizService.class);
    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    // ── Create ─────────────────────────────────────────────
    public Quiz createQuiz(Quiz quiz) {
        validateQuiz(quiz);
        quiz.setCreatedAt(LocalDateTime.now());
        Quiz saved = quizRepository.save(quiz);
        log.info("Quiz created: '{}' by teacherId={}", saved.getTitle(), saved.getTeacherId());
        return saved;
    }

    // ── Get All ────────────────────────────────────────────
    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    // ── Get by ID ──────────────────────────────────────────
    public Quiz getQuizById(String id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Quiz not found with id: " + id));
    }

    // ── Get by Teacher ─────────────────────────────────────
    public List<Quiz> getQuizzesByTeacher(String teacherId) {
        return quizRepository.findByTeacherId(teacherId);
    }

    // ── Update ─────────────────────────────────────────────
    public Quiz updateQuiz(String id, Quiz updated) {
        Quiz existing = getQuizById(id);
        validateQuiz(updated);

        existing.setTitle(updated.getTitle());
        existing.setSubject(updated.getSubject());
        existing.setDescription(updated.getDescription());
        existing.setDuration(updated.getDuration());
        existing.setQuestions(updated.getQuestions());

        Quiz saved = quizRepository.save(existing);
        log.info("Quiz updated: id={}", id);
        return saved;
    }

    // ── Delete ─────────────────────────────────────────────
    public void deleteQuiz(String id) {
        if (!quizRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Quiz not found with id: " + id);
        }
        quizRepository.deleteById(id);
        log.info("Quiz deleted: id={}", id);
    }

    // ── Internal validation ────────────────────────────────
    private void validateQuiz(Quiz quiz) {
        if (quiz.getTitle() == null || quiz.getTitle().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quiz title is required");
        }
        if (quiz.getSubject() == null || quiz.getSubject().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quiz subject is required");
        }
        if (quiz.getQuestions() == null || quiz.getQuestions().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Quiz must have at least one question");
        }
        quiz.getQuestions().forEach(q -> {
            if (q.getQuestionText() == null || q.getQuestionText().isBlank())
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Each question must have text");
            if (q.getOptions() == null || q.getOptions().size() != 4)
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Each question must have exactly 4 options");
            if (q.getCorrectAnswer() == null || q.getCorrectAnswer().isBlank())
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Each question must have a correct answer");
            if (!q.getOptions().contains(q.getCorrectAnswer()))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Correct answer must match one of the options");
        });
    }
}
