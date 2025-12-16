package com.quiz.app;

import com.quiz.app.view.MainFrame;
import javax.swing.SwingUtilities;

public class QuizApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}