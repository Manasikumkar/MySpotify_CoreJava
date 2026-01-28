// models/Song.java
package models;

public class Song {
    private String title;
    private String artist;
    private String album;
    private String genre;
    private String duration; //mm:ss
    private int durationInSeconds;

    public Song(String title, String artist, String album, String genre, String duration) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.genre = genre;
        this.duration = duration;
        this.durationInSeconds = convertToSeconds(duration);
    }

    private int convertToSeconds(String duration) {
        String[] parts = duration.split(":");
        int minutes = Integer.parseInt(parts[0]);
        int seconds = Integer.parseInt(parts[1]);
        return minutes * 60 + seconds;
    }

    
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getAlbum() { return album; }
    public String getGenre() { return genre; }
    public String getDuration() { return duration; }
    public int getDurationInSeconds() { return durationInSeconds; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Song song = (Song) obj;
        return title.equals(song.title) && artist.equals(song.artist);
    }

    @Override
    public int hashCode() {
        return title.hashCode() + artist.hashCode();
    }

    @Override
    public String toString() {
        return String.format("%-25s | %-20s | %-20s | %-15s | %s",
                title, artist, album, genre, duration);
    }
}