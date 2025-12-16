package com.quiz.app.view;

import javax.swing.*;
import java.awt.*;

public class WelcomePanel extends JPanel {

    public WelcomePanel(MainFrame frame) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(77, 240, 229));

        // 1. Title
        JLabel title = new JLabel("Welcome to Computer Quiz");
        title.setFont(new Font("SansSerif", Font.BOLD, 30));
        title.setForeground(Color.BLUE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 2. Instructions Box
        JPanel instructionBox = new JPanel();
        instructionBox.setLayout(new BoxLayout(instructionBox, BoxLayout.Y_AXIS));
        instructionBox.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        instructionBox.setBackground(new Color(224, 255, 255)); // Light Cyan
        instructionBox.setMaximumSize(new Dimension(600, 150));

        JLabel instTitle = new JLabel("Instructions");
        instTitle.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel i1 = new JLabel("• Total 10 Questions");
        JLabel i2 = new JLabel("• Time for each question is 15 seconds");

        instructionBox.add(instTitle);
        instructionBox.add(i1);
        instructionBox.add(i2);
        instructionBox.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 3. Start Button
        JButton startBtn = new JButton("Start Quiz");
        startBtn.setFont(new Font("Arial", Font.BOLD, 16));
        startBtn.setBackground(Color.BLUE);
        startBtn.setForeground(Color.WHITE);
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Event Listener: Switch to Quiz Panel
        startBtn.addActionListener(e -> {
            frame.showCard("QUIZ");
        });

        // Add everything with spacing
        add(Box.createVerticalStrut(50));
        add(title);
        add(Box.createVerticalStrut(30));
        add(instructionBox);
        add(Box.createVerticalStrut(30));
        add(startBtn);
    }
}