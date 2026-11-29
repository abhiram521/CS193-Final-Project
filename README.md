# 🎵 Spotify Music Analyzer

A beginner-friendly Java desktop application built as a final project for CS 19300 at Purdue University. This application imports user Spotify listening history, calculates core listening metrics, analyzes time-based trends, and visualizes data through an interactive Java Swing graphical user interface (GUI).

---

## 🚀 Features

* **Data Ingestion & Validation:** Parses and validates raw CSV listening history records safely using custom file I/O.
* **Statistics Engine:** Computes total plays, cumulative listening time in minutes, and frequency rankings for top artists and songs.
* **Schedule & Trend Analyzer:** Converts raw timestamps into calendar days to analyze listening habits across days of the week, rendered visually via a custom-painted bar chart.
* **Java Swing Dashboard:** A sleek, Spotify-themed dark mode desktop window featuring interactive controls and real-time data display.

---

## 🛠️ Tech Stack

* **Language:** Java 17+
* **GUI Framework:** Java Swing / AWT
* **Data Format:** CSV (Comma-Separated Values)
* **Version Control:** Git & GitHub

---

## 📁 Project Structure

```text
SpotifyMusicAnalyzer/
├── src/main/java/
│   ├── org/example/
│   │   ├── Main.java          # Entry point (Launches GUI)
│   │   └── DataImporter.java  # CSV parsing and data validation
│   ├── analytics/
│   │   ├── StatisticsEngine.java # Computes totals, durations, and top rankings
│   │   └── TrendAnalyzer.java    # Day-of-week trend calculations
│   ├── gui/
│   │   └── Dashboard.java        # Java Swing window and custom bar chart panel
│   └── models/
│       └── ListeningRecord.java  # Data model for individual track plays
└── data/
    └── sample-history.csv        # Sample dataset for testing
