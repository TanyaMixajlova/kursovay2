package com.example.kursovay2.service;

import com.example.kursovay2.domain.Question;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    // Используем Set для хранения уникальных вопросов
    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    //метод, выполняемый сразу после внедрения всех зависимостей в объект (бин), но до того, как этот объект начнет использоваться приложением.
    //В классе может быть только один метод с @PostConstruct
    @PostConstruct
    public void init() {
        add("Что такое инкапсуляция в Java?",
                "Инкапсуляция — это механизм объединения данных и методов, работающих с этими данными, " +
                        "в единое целое (класс) с ограничением доступа к внутренним компонентам.");

        add("В чём разница между абстрактным классом и интерфейсом?",
                "Абстрактный класс может иметь конструкторы, поля состояния и реализацию методов. " +
                        "Интерфейс (до Java 8) мог содержать только абстрактные методы. С Java 8 интерфейсы могут иметь default и static методы.");

        add("Что такое полиморфизм в ООП?",
                "Полиморфизм — это способность объектов с одинаковой спецификацией иметь различную реализацию. " +
                        "В Java достигается через переопределение методов (override) и перегрузку (overload).");

        add("Что такое исключение (Exception) в Java?",
                "Исключение — это событие, возникающее во время выполнения программы, которое нарушает нормальный поток инструкций. " +
                        "В Java исключения делятся на checked и unchecked.");

        add("В чём разница между List, Set и Map?",
                "List — упорядоченная коллекция с возможностью дубликатов. " +
                        "Set — коллекция без дубликатов. Map — коллекция пар ключ-значение, где ключи уникальны.");

        add("Что такое Stream API в Java?",
                "Stream API — это набор классов и интерфейсов для обработки коллекций данных в функциональном стиле. " +
                        "Позволяет выполнять фильтрацию, преобразование и агрегацию данных.");

        add("Что такое лямбда-выражение в Java?",
                "Лямбда-выражение — это анонимная функция, которая позволяет передавать код как аргумент метода. " +
                        "Синтаксис: (параметры) -> выражение или (параметры) -> { блок кода }.");

        add("Что такое Spring Boot?",
                "Spring Boot — это фреймворк на базе Spring, который упрощает создание standalone-приложений с минимальной конфигурацией. " +
                        "Предоставляет автоконфигурацию и встроенные серверы.");

        add("Что такое жизненный цикл бина в Spring?",
                "Жизненный цикл бина включает: создание экземпляра, внедрение зависимостей, " +
                        "вызов @PostConstruct методов, использование бина, вызов @PreDestroy методов и уничтожение.");

        add("Что такое Unit-тестирование и mock-объекты?",
                "Unit-тестирование — это тестирование отдельных модулей кода. " +
                        "Mock-объекты — это имитации реальных объектов, используемые для изоляции тестируемого кода от внешних зависимостей.");
    }

    @Override
    public void add(String questionText, String answerText) {
        questions.add(new Question(questionText, answerText));
    }

    @Override
    public void add(Question question) {
        questions.add(question);
    }

    @Override
    public boolean remove(Question question) {
        return questions.remove(question);
    }

    @Override
    public Set<Question> getAll() {
        return new HashSet<>(questions);
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            return null;
        }
        int randomIndex = random.nextInt(questions.size());
        Iterator<Question> iterator = questions.iterator();
        for (int i = 0; i < randomIndex; i++) {
            iterator.next();
        }
        return iterator.next();
    }
}






