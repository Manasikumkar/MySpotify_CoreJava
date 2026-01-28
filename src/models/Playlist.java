
package models;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String name;
    private List<Song> songs;
    private int totalPlayTime; // in seconds

    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
        this.totalPlayTime = 0;
    }

    public void addSong(Song song) {
        if (!songs.contains(song)) {
            songs.add(song);
            totalPlayTime += song.getDurationInSeconds();
        }
    }

    public void removeSong(Song song) {
        if (songs.remove(song)) {
            totalPlayTime -= song.getDurationInSeconds();
        }
    }

    public void rename(String newName) {
        this.name = newName;
    }

    
    public String getName() { return name; }
    public List<Song> getSongs() { return new ArrayList<>(songs); }
    public int getTotalPlayTime() { return totalPlayTime; }
    public int getSongCount() { return songs.size(); }

    public String getFormattedPlayTime() {
        int hours = totalPlayTime / 3600;
        int minutes = (totalPlayTime % 3600) / 60;
        int seconds = totalPlayTime % 60;
        
        if (hours > 0) {
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        }
        return String.format("%02d:%02d", minutes, seconds);
    }
}