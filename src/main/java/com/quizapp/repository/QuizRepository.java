package com.quizapp.repository;

import com.quizapp.model.Quiz;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data MongoDB repository for Quizzes.
 */
@Repository
public interface QuizRepository extends MongoRepository<Quiz, String> {

    List<Quiz> findByTeacherId(String teacherId);

    List<Quiz> findBySubjectIgnoreCase(String subject);

    List<Quiz> findByTitleContainingIgnoreCase(String title);
}
