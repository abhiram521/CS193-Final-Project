package analytics;

import models.ListeningRecord;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * StatisticsEngine processes a list of listening records to compute
 * core metrics such as total plays, listening duration, and top rankings.
 */
public class StatisticsEngine {

    /**
     * Calculates the total number of plays in the listening history.
     *
     * @param records The list of ListeningRecord objects.
     * @return The total count of tracks played.
     */
    public static int getTotalPlays(List<ListeningRecord> records) {
        return records.size();
    }

    /**
     * Calculates the total cumulative listening time in minutes.
     *
     * @param records The list of ListeningRecord objects.
     * @return Total listening time converted from milliseconds to minutes.
     */
    public static long getTotalListeningTimeMinutes(List<ListeningRecord> records) {
        long totalMillis = 0;
        // Sum up the milliseconds played for every record
        for (ListeningRecord record : records) {
            totalMillis += record.getDurationPlayed();
        }
        // Convert milliseconds to minutes (1,000 ms * 60 seconds)
        return totalMillis / (1000 * 60);
    }

    /**
     * Determines the user's top artist based on play frequency using a frequency map.
     *
     * @param records The list of ListeningRecord objects.
     * @return The name of the artist with the highest play count.
     */
    public static String getTopArtist(List<ListeningRecord> records) {
        if (records.isEmpty()) return "None";

        HashMap<String, Integer> artistCounts = new HashMap<>();

        // Count occurrences of each artist
        for (ListeningRecord record : records) {
            String artist = record.getArtistName();
            artistCounts.put(artist, artistCounts.getOrDefault(artist, 0) + 1);
        }

        String topArtist = "None";
        int maxPlays = 0;

        // Iterate through the map to find the artist with the maximum plays
        for (Map.Entry<String, Integer> entry : artistCounts.entrySet()) {
            if (entry.getValue() > maxPlays) {
                maxPlays = entry.getValue();
                topArtist = entry.getKey();
            }
        }
        return topArtist + " (" + maxPlays + " plays)";
    }

    /**
     * Determines the user's most frequently played song track.
     *
     * @param records The list of ListeningRecord objects.
     * @return The name of the top track.
     */
    public static String getTopSong(List<ListeningRecord> records) {
        if (records.isEmpty()) return "None";

        HashMap<String, Integer> trackCounts = new HashMap<>();

        // Count occurrences of each track name
        for (ListeningRecord record : records) {
            String track = record.getTrackName();
            trackCounts.put(track, trackCounts.getOrDefault(track, 0) + 1);
        }

        String topSong = "None";
        int maxPlays = 0;

        // Iterate through the map to find the track with the maximum plays
        for (Map.Entry<String, Integer> entry : trackCounts.entrySet()) {
            if (entry.getValue() > maxPlays) {
                maxPlays = entry.getValue();
                topSong = entry.getKey();
            }
        }
        return topSong + " (" + maxPlays + " plays)";
    }
}