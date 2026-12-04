package com.example.kursovay2.service;

import com.example.kursovay2.domain.Question;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        int totalQuestions = questionService.getAll().size();


        // Проверка на превышение количества доступных вопросов
        if (amount > totalQuestions) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Запрошенное количество вопросов превышает доступное");
        }
        // Используем Set для обеспечения уникальности
        Set<Question> result = new HashSet<>();

        while (result.size() < amount) {
            Question randomQuestion = questionService.getRandomQuestion();
            result.add(randomQuestion);
        }
        return result;
    }

}
