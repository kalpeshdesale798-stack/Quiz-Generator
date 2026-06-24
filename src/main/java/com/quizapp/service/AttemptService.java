package com.quizapp.service;

import com.quizapp.model.Attempt;
import com.quizapp.model.Quiz;
import com.quizapp.model.Question;
import com.quizapp.repository.AttemptRepository;
import com.quizapp.repository.QuizRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

/**
 * AttemptService — handles quiz submission and score calculation.
 */
@Service
public class AttemptService {

    private static final Logger log = LoggerFactory.getLogger(AttemptService.class);
    private final AttemptRepository attemptRepository;
    private final QuizRepository    quizRepository;

    public AttemptService(AttemptRepository attemptRepository, QuizRepository quizRepository) {
        this.attemptRepository = attemptRepository;
        this.quizRepository = quizRepository;
    }

    // ── Submit a quiz attempt ──────────────────────────────
    public Attempt submitAttempt(Attempt attempt) {
        if (attempt.getStudentId() == null || attempt.getStudentId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "studentId is required");
        }
        if (attempt.getQuizId() == null || attempt.getQuizId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "quizId is required");
        }

        if (attemptRepository.existsByQuizIdAndStudentId(attempt.getQuizId(), attempt.getStudentId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You have already attempted this quiz.");
        }

        // Look up the quiz to auto-calculate score server-side (authoritative)
        Quiz quiz = quizRepository.findById(attempt.getQuizId()).orElse(null);

        if (quiz != null && attempt.getAnswers() != null) {
            List<Question> questions = quiz.getQuestions();
            int correct = 0;
            for (Question q : questions) {
                String expected = q.getCorrectAnswer();
                String submitted = attempt.getAnswers().get(q.getId());
                if (expected != null && expected.equals(submitted)) {
                    correct++;
                }
            }
            attempt.setScore(correct);
            attempt.setTotal(questions.size());
            attempt.setPercent(questions.size() > 0
                    ? (int) Math.round((correct * 100.0) / questions.size())
                    : 0);
            attempt.setQuizTitle(quiz.getTitle());
            attempt.setSubject(quiz.getSubject());
        }

        attempt.setDate(LocalDateTime.now());
        Attempt saved = attemptRepository.save(attempt);
        log.info("Attempt saved: studentId={} quizId={} score={}/{}",
                saved.getStudentId(), saved.getQuizId(), saved.getScore(), saved.getTotal());
        return saved;
    }

    // ── Get all attempts (teacher view) ───────────────────
    public List<Attempt> getAllAttempts() {
        return attemptRepository.findAll();
    }

    // ── Get attempts by student ────────────────────────────
    public List<Attempt> getAttemptsByStudent(String studentId) {
        return attemptRepository.findByStudentIdOrderByDateDesc(studentId);
    }

    // ── Get attempts by quiz ───────────────────────────────
    public List<Attempt> getAttemptsByQuiz(String quizId) {
        return attemptRepository.findByQuizId(quizId);
    }

    // ── Get single attempt ─────────────────────────────────
    public Attempt getAttemptById(String id) {
        return attemptRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Attempt not found with id: " + id));
    }
}
