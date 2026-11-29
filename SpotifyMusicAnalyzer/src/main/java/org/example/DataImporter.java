package org.example;

import models.ListeningRecord;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataImporter {

    public static List<ListeningRecord> importCSV(String filePath) {
        List<ListeningRecord> records = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false; // Skip CSV header row
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String trackName = parts[0].trim();
                    String artistName = parts[1].trim();
                    String albumName = parts[2].trim();
                    long timestamp = Long.parseLong(parts[3].trim());
                    int durationPlayed = Integer.parseInt(parts[4].trim());

                    // Validate record before adding it to our list
                    if (isValidRecord(trackName, artistName, durationPlayed)) {
                        ListeningRecord record = new ListeningRecord(trackName, artistName, albumName, timestamp, durationPlayed);
                        records.add(record);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return records;
    }

    // Validation helper method to catch malformed rows
    private static boolean isValidRecord(String trackName, String artistName, int durationPlayed) {
        if (trackName == null || trackName.isEmpty()) return false;
        if (artistName == null || artistName.isEmpty()) return false;
        if (durationPlayed < 0) return false;
        return true;
    }
}