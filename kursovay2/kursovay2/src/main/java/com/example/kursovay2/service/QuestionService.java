package com.example.kursovay2.service;

import com.example.kursovay2.domain.Question;

import java.util.Set;

public interface QuestionService {
    // Получить случайный вопрос
    Question getRandomQuestion();

    // Получить все вопросы
    Set<Question> getAll();

    // Добавить вопрос (перегрузка метода)
    void add(Question question);

    // Добавить вопрос по тексту вопроса и ответа
    void add(String question, String answer);

    // Удалить вопрос
    boolean remove(Question question);

}
