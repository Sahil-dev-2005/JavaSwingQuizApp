package com.quiz.app.service;

import com.google.gson.Gson;
import com.quiz.app.model.ApiResponse;
import com.quiz.app.model.Question;

import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class QuizAPIService {

    private static final String API_URL = "https://opentdb.com/api.php?amount=10&category=18&type=multiple";

    // Flag to track source
    private boolean lastFetchSuccessful = false;

    public boolean isLastFetchSuccessful() {
        return lastFetchSuccessful;
    }

    public List<Question> fetchQuestions() {
        // 1. Try fetching from the Internet
        try {
            System.out.println("Attempting to connect to API...");
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Gson gson = new Gson();
                ApiResponse apiResponse = gson.fromJson(response.body(), ApiResponse.class);
                lastFetchSuccessful = true;
                System.out.println("API Success!");
                return apiResponse.getResults();
            }
        } catch (Exception e) {
            System.out.println("API Request failed. Switching to Fallback...");
        }

        // 2. Fallback
        lastFetchSuccessful = false;
        return loadFallbackQuestions();
    }

    private List<Question> loadFallbackQuestions() {
        try (Reader reader = new InputStreamReader(getClass().getClassLoader().getResourceAsStream("questions.json"))) {
            Gson gson = new Gson();
            ApiResponse apiResponse = gson.fromJson(reader, ApiResponse.class);
            return apiResponse.getResults();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}