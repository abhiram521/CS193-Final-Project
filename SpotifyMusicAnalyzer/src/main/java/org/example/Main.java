package org.example;

import gui.Dashboard;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Automatically launch the GUI Dashboard when Main runs
        SwingUtilities.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
    }
}