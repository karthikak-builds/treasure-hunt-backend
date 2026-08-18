package com.karthika.treasurehunt.service;

import com.karthika.treasurehunt.entity.Quiz;
import com.karthika.treasurehunt.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public List<Quiz> getQuizByDoor(String doorId) {
        return quizRepository.findByDoorId(doorId);
    }

    public boolean checkAnswer(
            Long quizId,
            String answer) {

        Quiz quiz =
                quizRepository.findById(quizId)
                        .orElse(null);

        if (quiz == null) {
            return false;
        }

        return quiz.getCorrectAnswer()
                .equalsIgnoreCase(answer);
    }
}