package gui;

import analytics.StatisticsEngine;
import analytics.TrendAnalyzer;
import models.ListeningRecord;
import org.example.DataImporter;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// Custom Chart Panel using basic Java arrays and graphics (no Maps)
class ChartPanel extends JPanel {
    private int[] dayCounts;

    public void setData(int[] dayCounts) {
        this.dayCounts = dayCounts;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (dayCounts == null) {
            g.setColor(Color.WHITE);
            g.drawString("Click load to view trend graph", 30, 50);
            return;
        }

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int padding = 30;
        int graphWidth = width - 2 * padding;
        int graphHeight = height - 2 * padding;

        // Draw background
        g2d.setColor(new Color(24, 24, 24));
        g2d.fillRect(0, 0, width, height);

        // Find max value for scaling the bars
        int maxPlays = 1;
        for (int val : dayCounts) {
            if (val > maxPlays) maxPlays = val;
        }

        String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int barWidth = graphWidth / days.length - 10;

        for (int i = 0; i < days.length; i++) {
            int plays = dayCounts[i];

            // Calculate bar height proportional to max plays
            int barHeight = (int) ((double) plays / maxPlays * (graphHeight - 30));
            int x = padding + i * (graphWidth / days.length) + 5;
            int y = height - padding - barHeight;

            // Draw Spotify Green bar
            g2d.setColor(new Color(30, 215, 96));
            g2d.fillRect(x, y, barWidth, barHeight);

            // Draw labels
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.PLAIN, 11));
            g2d.drawString(days[i], x + 2, height - padding + 15);
            g2d.drawString(String.valueOf(plays), x + (barWidth / 3), y - 5);
        }
    }
}

public class Dashboard extends JFrame {

    private JLabel statsLabel;
    private ChartPanel chartPanel;

    public Dashboard() {
        setTitle("Spotify Music Analyzer");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header Title
        JLabel titleLabel = new JLabel("Your Spotify Listening Dashboard", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(30, 215, 96)); // Spotify Green
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(18, 18, 18));
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Center Split Panel (Text Stats on Left, Graph on Right)
        JPanel splitPanel = new JPanel(new GridLayout(1, 2));

        statsLabel = new JLabel("<html><div style='text-align: center;'>Click the button below to load data.</div></html>", JLabel.CENTER);
        statsLabel.setForeground(Color.WHITE);
        statsLabel.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(24, 24, 24));
        leftPanel.add(statsLabel);

        chartPanel = new ChartPanel();

        splitPanel.add(leftPanel);
        splitPanel.add(chartPanel);
        add(splitPanel, BorderLayout.CENTER);

        // Bottom Button Panel
        JButton loadButton = new JButton("Load & Analyze Spotify History");
        loadButton.setBackground(new Color(30, 215, 96));
        loadButton.setForeground(Color.BLACK);
        loadButton.setFocusPainted(false);
        loadButton.setFont(new Font("Arial", Font.BOLD, 14));

        loadButton.addActionListener(e -> {
            List<ListeningRecord> records = DataImporter.importCSV("data/sample-history.csv");

            if (records.isEmpty()) {
                statsLabel.setText("Error: Could not load sample-history.csv");
                return;
            }

            int totalPlays = StatisticsEngine.getTotalPlays(records);
            long totalMinutes = StatisticsEngine.getTotalListeningTimeMinutes(records);
            String topArtist = StatisticsEngine.getTopArtist(records);
            String topSong = StatisticsEngine.getTopSong(records);

            // Get array data for trend chart
            int[] weeklyPlays = TrendAnalyzer.getPlaysPerDayArray(records);

            // Update text stats
            statsLabel.setText("<html><div style='padding: 10px; color: white;'>" +
                    "<b>Total Plays:</b> " + totalPlays + "<br>" +
                    "<b>Listening Time:</b> " + totalMinutes + " mins<br>" +
                    "<b>Top Artist:</b> " + topArtist + "<br>" +
                    "<b>Top Song:</b> " + topSong +
                    "</div></html>");

            // Update chart graph data
            chartPanel.setData(weeklyPlays);
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(18, 18, 18));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        bottomPanel.add(loadButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
    }
}