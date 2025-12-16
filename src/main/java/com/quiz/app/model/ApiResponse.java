package com.quiz.app.model;

import java.util.List;

public class ApiResponse {
    private int response_code;
    private List<Question> results;

    public List<Question> getResults() {
        return results;
    }
}