package com.quizapp.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Attempts collection — records each student's quiz submission.
 */
@Document(collection = "attempts")
public class Attempt {

    @Id
    private String id;

    private String studentId;
    private String studentName;

    private String quizId;
    private String quizTitle;
    private String subject;

    /** Answers submitted by the student (mapped by question ID) */
    private Map<String, String> answers;

    private int score;
    private int total;
    private int percent;

    private LocalDateTime date = LocalDateTime.now();

    public Attempt() {}

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getQuizId() { return quizId; }
    public void setQuizId(String quizId) { this.quizId = quizId; }
    public String getQuizTitle() { return quizTitle; }
    public void setQuizTitle(String quizTitle) { this.quizTitle = quizTitle; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public Map<String, String> getAnswers() { return answers; }
    public void setAnswers(Map<String, String> answers) { this.answers = answers; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }
    public int getPercent() { return percent; }
    public void setPercent(int percent) { this.percent = percent; }
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}
