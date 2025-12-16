package com.quiz.app.view;

import javax.swing.*;
import java.awt.*;

public class ScorePanel extends JPanel {
    private MainFrame frame;
    private JLabel scoreLabel;
    private JLabel remarkLabel;

    public ScorePanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(77, 240, 229));

        JLabel title = new JLabel("Quiz Completed!");
        title.setFont(new Font("Orbitron", Font.BOLD, 30));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        scoreLabel = new JLabel("Your Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        remarkLabel = new JLabel("");
        remarkLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton restartBtn = new JButton("Play Again");
        restartBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        restartBtn.addActionListener(e -> frame.showCard("WELCOME"));

        add(Box.createVerticalStrut(50));
        add(title);
        add(Box.createVerticalStrut(30));
        add(scoreLabel);
        add(remarkLabel);
        add(Box.createVerticalStrut(30));
        add(restartBtn);

        // Update score whenever this panel is shown
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                updateScore();
            }
        });
    }

    private void updateScore() {
        int score = frame.finalScore;
        scoreLabel.setText("Your Score: " + score + "/10");

        if (score >= 8) remarkLabel.setText("Excellent! You're a computer whiz! \uD83E\uDDE0");
        else if (score >= 5) remarkLabel.setText("Good job! A solid score. \uD83D\uDC4D");
        else remarkLabel.setText("Keep practicing! \uD83D\uDCDA");
    }
}