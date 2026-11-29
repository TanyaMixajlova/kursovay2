package com.example.kursovay2.domain;

import java.util.Objects;

public class Question {
    private String question;
    private String answer;


    // Конструктор с параметрами
    public Question(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    // Геттеры и сеттеры
    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    // Метод toString
    @Override
    public String toString() {
        return "Question{" + "question='" + question + "'" +
                ", answer='" + answer + "'}";
    }
    // equals и hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Question question1 = (Question) o;
        return Objects.equals(question, question1.question) && Objects.equals(answer, question1.answer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, answer);
    }
}

