# Spotify Music Analyzer

A Java desktop application developed as the final project for CS 19300 at Purdue University. This system ingests and validates user Spotify listening history, calculates core analytics metrics, analyzes time-based trends, and visualizes playback patterns through an interactive Java Swing graphical user interface.

---

## Key Features

* **Data Ingestion & Validation:** Safely reads, parses, and validates raw CSV listening history records using custom file input/output logic.
* **Statistics Engine:** Computes total play counts, cumulative listening time in minutes, and frequency rankings for top artists and songs.
* **Schedule & Trend Analysis:** Converts raw epoch timestamps into calendar days to analyze user listening habits across days of the week, rendered visually via a custom-painted bar chart.
* **Graphical User Interface:** Features a Spotify-themed dark mode desktop dashboard built with Java Swing, offering intuitive controls and real-time data visualization.

---

## Technical Stack

* **Language:** Java 17+
* **GUI Framework:** Java Swing / AWT
* **Data Format:** CSV (Comma-Separated Values)
* **Version Control:** Git & GitHub

---

## Project Architecture

```text
SpotifyMusicAnalyzer/
├── src/main/java/
│   ├── org/example/
│   │   ├── Main.java          # Application entry point (Launches GUI)
│   │   └── DataImporter.java  # CSV parsing and data validation logic
│   ├── analytics/
│   │   ├── StatisticsEngine.java # Computes totals, durations, and rankings
│   │   └── TrendAnalyzer.java    # Day-of-week trend calculations
│   ├── gui/
│   │   └── Dashboard.java        # Java Swing window and custom bar chart panel
│   └── models/
│       └── ListeningRecord.java  # Data model representing individual track plays
└── data/
    └── sample-history.csv        # Sample dataset used for testing and validation




Link to the video: https://youtu.be/qp2-8MWGilM
