package com.quizapp.repository;

import com.quizapp.model.Attempt;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data MongoDB repository for Attempts.
 */
@Repository
public interface AttemptRepository extends MongoRepository<Attempt, String> {

    List<Attempt> findByStudentId(String studentId);

    List<Attempt> findByQuizId(String quizId);

    List<Attempt> findByStudentIdOrderByDateDesc(String studentId);

    long countByQuizId(String quizId);

    boolean existsByQuizIdAndStudentId(String quizId, String studentId);
}
