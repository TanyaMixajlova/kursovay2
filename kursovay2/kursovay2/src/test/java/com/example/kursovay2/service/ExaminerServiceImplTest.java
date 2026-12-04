package com.example.kursovay2.service;

import com.example.kursovay2.domain.Question;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void testGetQuestionsNormal() {
        // Используем List для доступа по индексу
        List<Question> allQuestions = Arrays.asList(
                new Question("Q1", "A1"),
                new Question("Q2", "A2"),
                new Question("Q3", "A3")
        );

        // Для getAll() оборачиваем в HashSet, т.к. метод возвращает Set
        when(questionService.getAll()).thenReturn(new HashSet<>(allQuestions));

        when(questionService.getRandomQuestion())
                .thenReturn(allQuestions.get(0))
                .thenReturn(allQuestions.get(1))
                .thenReturn(allQuestions.get(2));

        Collection<Question> result = examinerService.getQuestions(3);

        assertEquals(3, result.size());
        verify(questionService, times(3)).getRandomQuestion();
    }

    @Test
    void testGetQuestionsAmountZero() {
        when(questionService.getAll()).thenReturn(
                new HashSet<>(Arrays.asList(new Question("Q1", "A1")))
        );

        Collection<Question> result = examinerService.getQuestions(0);

        assertTrue(result.isEmpty());
        verify(questionService, never()).getRandomQuestion();
    }

    @Test
    void testGetQuestionsExceedsAvailable() {
        when(questionService.getAll()).thenReturn(
                new HashSet<>(Arrays.asList(
                        new Question("Q1", "A1"),
                        new Question("Q2", "A2")
                ))
        );

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(5));

        assertEquals("400 BAD_REQUEST", exception.getStatusCode().toString());
    }

    @Test
    void testGetQuestionsUniqueness() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");

        when(questionService.getAll()).thenReturn(
                new HashSet<>(Arrays.asList(q1, q2))
        );

        when(questionService.getRandomQuestion())
                .thenReturn(q1)
                .thenReturn(q1) // Дубликат!
                .thenReturn(q2);

        Collection<Question> result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
        assertTrue(result.contains(q1));
        assertTrue(result.contains(q2));
    }

}