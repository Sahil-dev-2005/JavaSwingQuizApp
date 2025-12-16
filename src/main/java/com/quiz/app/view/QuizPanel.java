package com.quiz.app.view;

import com.quiz.app.model.Question;
import com.quiz.app.service.QuizAPIService;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class QuizPanel extends JPanel {
    private MainFrame frame;
    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;
    private int timeLeft = 15;
    private Timer timer;
    private boolean isAnswered = false; // Logic lock

    // UI Components
    private JLabel questionLabel;
    private JLabel timerLabel;
    private JPanel optionsPanel;
    private JButton nextBtn;

    public QuizPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE); // Keep quiz area clean white

        // --- Header (Timer & Score placeholder) ---
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);

        timerLabel = new JLabel("Time Left: 15s");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setForeground(Color.RED);
        // CHANGE: Add Margin (Top: 15, Left: 0, Bottom: 0, Right: 20)
        timerLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 20));

        header.add(timerLabel, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // --- Center (Question & Options) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.WHITE);

        questionLabel = new JLabel("Loading...");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 20));
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        optionsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        optionsPanel.setBackground(Color.WHITE);
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50)); // Margins for options

        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(questionLabel);
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(optionsPanel);

        add(centerPanel, BorderLayout.CENTER);

        // --- Footer (Next Button) ---
        nextBtn = new JButton("Next Question");
        nextBtn.setVisible(false);
        nextBtn.setBackground(new Color(50, 205, 50)); // Lime Green
        nextBtn.setForeground(Color.WHITE);
        nextBtn.addActionListener(e -> nextQuestion());

        // Wrap button in a panel to add margin
        JPanel footer = new JPanel();
        footer.setBackground(Color.WHITE);
        footer.add(nextBtn);
        add(footer, BorderLayout.SOUTH);

        // --- Load Data when this panel is shown ---
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                if (questions == null) { // Only load once
                    startQuiz();
                }
            }
        });
    }

    private void startQuiz() {
        currentIndex = 0;
        score = 0;

        new Thread(() -> {
            QuizAPIService service = new QuizAPIService();
            questions = service.fetchQuestions();

            // Check if we got data and update Title
            boolean isLive = !questions.isEmpty() && service.isLastFetchSuccessful();

            SwingUtilities.invokeLater(() -> {
                if (isLive) frame.setTitle("Online Quiz App (Live Mode)");
                else frame.setTitle("Online Quiz App (Offline Mode)");

                displayQuestion();
            });
        }).start();
    }

    private void displayQuestion() {
        if (currentIndex >= questions.size()) {
            endQuiz();
            return;
        }

        // Reset Logic
        timeLeft = 15;
        isAnswered = false; // Unlock clicks
        nextBtn.setVisible(false);
        optionsPanel.removeAll();

        Question q = questions.get(currentIndex);
        questionLabel.setText("<html><div style='text-align: center; width: 500px;'>" + q.getQuestionText() + "</div></html>");

        List<String> answers = new ArrayList<>(q.getIncorrectAnswers());
        answers.add(q.getCorrectAnswer());
        Collections.shuffle(answers);

        for (String ans : answers) {
            JButton btn = new JButton("<html>" + ans + "</html>");
            btn.setFont(new Font("Arial", Font.PLAIN, 14));
            btn.setBackground(new Color(240, 240, 240)); // Light Gray default
            btn.setFocusPainted(false);

            // Logic Lock Listener
            btn.addActionListener(e -> {
                if (!isAnswered) { // Only run if not answered yet
                    checkAnswer(btn, ans, q.getCorrectAnswer());
                }
            });
            optionsPanel.add(btn);
        }

        optionsPanel.revalidate();
        optionsPanel.repaint();
        startTimer();
    }

    private void startTimer() {
        if (timer != null) timer.stop();
        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time Left: " + timeLeft + "s");
            if (timeLeft <= 0) {
                timer.stop();
                handleTimeUp();
            }
        });
        timer.start();
    }

    private void handleTimeUp() {
        isAnswered = true; // Lock clicks
        JOptionPane.showMessageDialog(this, "Time's Up!");
        showCorrectAnswer();
        nextBtn.setVisible(true);
    }

    private void checkAnswer(JButton selectedBtn, String selectedAns, String correctAns) {
        timer.stop();
        isAnswered = true; // Lock clicks

        if (selectedAns.equals(correctAns)) {
            score++;
            selectedBtn.setBackground(Color.GREEN);
        } else {
            selectedBtn.setBackground(Color.PINK);
            showCorrectAnswer();
        }

        nextBtn.setVisible(true);
    }

    private void showCorrectAnswer() {
        Question q = questions.get(currentIndex);
        String correct = q.getCorrectAnswer();

        for (Component c : optionsPanel.getComponents()) {
            JButton b = (JButton) c;
            // Simple string check
            if (b.getText().contains(correct)) {
                b.setBackground(Color.GREEN);
            }
        }
    }

    private void nextQuestion() {
        currentIndex++;
        displayQuestion();
    }

    private void endQuiz() {
        frame.finalScore = score;
        frame.showCard("SCORE");
    }
}