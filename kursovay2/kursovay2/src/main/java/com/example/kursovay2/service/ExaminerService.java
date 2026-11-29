package com.example.kursovay2.service;
import com.example.kursovay2.domain.Question;
import java.util.Collection;

public interface ExaminerService {
    // список вопросов определенного количества
    Collection<Question> getQuestions(int amount);
}
