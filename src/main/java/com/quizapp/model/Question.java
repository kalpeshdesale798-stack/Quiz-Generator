package com.quizapp.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

/**
 * Embedded document — represents a single MCQ inside a Quiz.
 */
public class Question {

    private String id = java.util.UUID.randomUUID().toString();

    @NotBlank(message = "Question text is required")
    private String questionText;

    @Size(min = 4, max = 4, message = "Exactly 4 options required")
    private List<String> options;

    @NotBlank(message = "Correct answer is required")
    private String correctAnswer;

    public Question() {}

    public Question(String id, String questionText, List<String> options, String correctAnswer) {
        if (id != null) this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    // Getters and Setters
    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    public List<String> getOptions() { return options; }
    public void setOptions(List<String> options) { this.options = options; }
    public String getCorrectAnswer() { return correctAnswer; }
    public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer; }
}
