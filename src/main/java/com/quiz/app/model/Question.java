package com.quiz.app.model;

import java.util.List;

public class Question {
    // Fields match JSON keys exactly
    private String type;
    private String difficulty;
    private String category;
    private String question;
    private String correct_answer;
    private List<String> incorrect_answers;

    // Getters
    public String getQuestionText() { return question; }
    public String getCorrectAnswer() { return correct_answer; }
    public List<String> getIncorrectAnswers() { return incorrect_answers; }
}