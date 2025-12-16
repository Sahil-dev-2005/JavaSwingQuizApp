package com.quiz.app.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public CardLayout cardLayout;
    public JPanel mainContainer;

    // Store user score globally (Simple State Management)
    public int finalScore = 0;

    public MainFrame() {
        setTitle("Online Quiz App");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        // Add the Panels (The "Pages")
        // We pass 'this' (MainFrame) to panels so they can call methods like showCard()
        mainContainer.add(new WelcomePanel(this), "WELCOME");
        mainContainer.add(new QuizPanel(this), "QUIZ");
        mainContainer.add(new ScorePanel(this), "SCORE");

        add(mainContainer);
        setVisible(true);
    }

    // Helper to switch screens
    public void showCard(String cardName) {
        cardLayout.show(mainContainer, cardName);
    }
}