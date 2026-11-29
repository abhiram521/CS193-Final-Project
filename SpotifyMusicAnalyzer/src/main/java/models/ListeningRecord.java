package models;

public class ListeningRecord {
    private String trackName;
    private String artistName;
    private String albumName;
    private long timestamp;
    private int durationPlayed; // in milliseconds

    public ListeningRecord(String trackName, String artistName, String albumName, long timestamp, int durationPlayed) {
        this.trackName = trackName;
        this.artistName = artistName;
        this.albumName = albumName;
        this.timestamp = timestamp;
        this.durationPlayed = durationPlayed;
    }

    public String getTrackName() { return trackName; }
    public String getArtistName() { return artistName; }
    public String getAlbumName() { return albumName; }
    public long getTimestamp() { return timestamp; }
    public int getDurationPlayed() { return durationPlayed; }
}