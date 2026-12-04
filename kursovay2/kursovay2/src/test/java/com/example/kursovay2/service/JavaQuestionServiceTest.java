package com.example.kursovay2.service;
import com.example.kursovay2.domain.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class JavaQuestionServiceTest {

    private JavaQuestionService service;

    // Метод выполняется перед каждым тестом, создавая "чистый" сервис
    @BeforeEach
    void setUp() {
        service = new JavaQuestionService();
    }

    @Test
    void testAddStringString() {
        String questionText = "Что такое Java?";
        String answerText = "Язык программирования";
        int sizeBefore = service.getAll().size();

        service.add(questionText, answerText);

        assertEquals(sizeBefore + 1, service.getAll().size());
        assertTrue(service.getAll().contains(new Question(questionText, answerText)));
    }

    @Test
    void testAddDuplicateStrings() {
        service.add("Вопрос 1?", "Ответ 1");
        service.add("Вопрос 1?", "Ответ 1"); // Дубликат
        assertEquals(1, service.getAll().size(), "Размер не должен измениться при добавлении дубликата");
    }

    // Тесты метода add(Question)
    @Test
    void testAddQuestionObject() {
        Question q = new Question("Вопрос 2?", "Ответ 2");
        service.add(q);
        assertTrue(service.getAll().contains(q));
    }

    // Тесты метода remove(Question)
    @Test
    void testRemoveExistingQuestion() {
        Question q = new Question("Вопрос 1?", "Ответ 1");
        service.add(q);

        boolean isRemoved = service.remove(q);

        assertTrue(isRemoved);
        assertTrue(service.getAll().isEmpty());
    }

    @Test
    void testRemoveFromEmptyCollection() {
        // попытка удаления из пустой коллекции
        Question q = new Question("Несуществующий вопрос", "Ответ");
        boolean isRemoved = service.remove(q);

        assertFalse(isRemoved); // Вернёт false, так как элемента нет
        assertTrue(service.getAll().isEmpty());
    }

    // Тесты метода getAll()
    @Test
    void testGetAllEmpty() {
        // Сценарий: получение из пустой коллекции
        Set<Question> all = service.getAll();
        assertTrue(all.isEmpty());
    }

    @Test
    void testGetAllReturnsCopy() {
        service.add("Q", "A");
        Set<Question> all = service.getAll();
        all.clear(); // Пытаемся очистить возвращенную коллекцию

        // Исходная коллекция в сервисе не должна пострадать
        assertEquals(1, service.getAll().size());
    }

    // Тесты метода getRandomQuestion()
    @Test
    void testGetRandomQuestionFromEmpty() {
        // Сценарий: получение из пустой коллекции
        Question random = service.getRandomQuestion();
        assertNull(random);
    }

    @Test
    void testGetRandomQuestionNotEmpty() {
        service.add("Q1", "A1");
        service.add("Q2", "A2");
        service.add("Q3", "A3");

        Question random = service.getRandomQuestion();

        assertNotNull(random);
        assertTrue(service.getAll().contains(random), "Случайный вопрос должен быть в коллекции");
    }
}

