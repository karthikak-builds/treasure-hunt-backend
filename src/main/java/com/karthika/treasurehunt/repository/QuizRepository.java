package com.karthika.treasurehunt.repository;

import com.karthika.treasurehunt.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizRepository
        extends JpaRepository<Quiz, Long> {

    List<Quiz> findByDoorId(String doorId);
}