// services/PlaylistManager.java
package services;

import models.Playlist;
import models.Song;
import models.User;
import exceptions.PlaylistException;
import exceptions.SongException;
import java.util.List;
import java.util.Map;

public class PlaylistManager {
    private MusicLibrary musicLibrary;

    public PlaylistManager(MusicLibrary musicLibrary) {
        this.musicLibrary = musicLibrary;
    }

    public void createPlaylist(String username, String playlistName, User user) 
            throws PlaylistException {
        if (playlistName.trim().isEmpty()) {
            throw new PlaylistException("Playlist name cannot be empty!");
        }
        if (user.getPlaylist(playlistName) != null) {
            throw new PlaylistException("Playlist '" + playlistName + "' already exists!");
        }
        
        user.createPlaylist(playlistName);
        System.out.println("Playlist '" + playlistName + "' created successfully!");
    }

    public void deletePlaylist(String playlistName, Map<String, Playlist> userPlaylists) 
            throws PlaylistException {
        if (!userPlaylists.containsKey(playlistName)) {
            throw new PlaylistException("Playlist '" + playlistName + "' not found!");
        }
        
        userPlaylists.remove(playlistName);
        System.out.println("Playlist '" + playlistName + "' deleted successfully!");
    }

 // In PlaylistManager.java - Update renamePlaylist() method:

    public void renamePlaylist(String oldName, String newName, Map<String, Playlist> userPlaylists) 
            throws PlaylistException {
        if (oldName == null || oldName.trim().isEmpty()) {
            throw new PlaylistException("Current playlist name cannot be empty!");
        }
        
        if (newName == null || newName.trim().isEmpty()) {
            throw new PlaylistException("New playlist name cannot be empty!");
        }
        
        if (!userPlaylists.containsKey(oldName)) {
            throw new PlaylistException("Playlist '" + oldName + "' not found!");
        }
        
        // Don't throw error if renaming to same name (just ignore)
        if (oldName.equals(newName)) {
            return;
        }
        
        if (userPlaylists.containsKey(newName)) {
            throw new PlaylistException("Playlist '" + newName + "' already exists!");
        }
        
        Playlist playlist = userPlaylists.remove(oldName);
        playlist.rename(newName);
        userPlaylists.put(newName, playlist);
        System.out.println("Playlist renamed to '" + newName + "' successfully!");
    }

    public void addSongToPlaylist(String songTitle, String playlistName, Map<String, Playlist> userPlaylists) 
            throws SongException, PlaylistException {
        if (!userPlaylists.containsKey(playlistName)) {
            throw new PlaylistException("Playlist '" + playlistName + "' not found!");
        }
        
        Song song = musicLibrary.findSongByTitle(songTitle);
        if (song == null) {
            throw new SongException("Song '" + songTitle + "' not found in library!");
        }
        
        Playlist playlist = userPlaylists.get(playlistName);
        // Check if song already exists in playlist
        if (playlist.getSongs().stream().anyMatch(s -> s.getTitle().equalsIgnoreCase(song.getTitle()))) {
            throw new SongException("Song '" + songTitle + "' already exists in playlist!");
        }
        
        playlist.addSong(song);
        System.out.println("Song '" + songTitle + "' added to playlist '" + playlistName + "'!");
    }

    public void removeSongFromPlaylist(String songTitle, String playlistName, Map<String, Playlist> userPlaylists) 
            throws SongException, PlaylistException {
        if (!userPlaylists.containsKey(playlistName)) {
            throw new PlaylistException("Playlist '" + playlistName + "' not found!");
        }
        
        Playlist playlist = userPlaylists.get(playlistName);
        Song song = playlist.getSongs().stream()
                .filter(s -> s.getTitle().equalsIgnoreCase(songTitle))
                .findFirst()
                .orElse(null);
                
        if (song == null) {
            throw new SongException("Song '" + songTitle + "' not found in playlist!");
        }
        
        playlist.removeSong(song);
        System.out.println("Song '" + songTitle + "' removed from playlist '" + playlistName + "'!");
    }

    public void playPlaylist(String playlistName, Map<String, Playlist> userPlaylists) 
            throws PlaylistException, InterruptedException {
        if (!userPlaylists.containsKey(playlistName)) {
            throw new PlaylistException("Playlist '" + playlistName + "' not found!");
        }
        
        Playlist playlist = userPlaylists.get(playlistName);
        List<Song> songs = playlist.getSongs();
        
        if (songs.isEmpty()) {
            throw new PlaylistException("Playlist is empty! Add songs to play.");
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("NOW PLAYING: " + playlistName);
        System.out.println("=".repeat(60));
        
        for (Song song : songs) {
            playSong(song);
        }
        
        System.out.println("=".repeat(60));
        System.out.println("Playlist finished! Total playtime: " + playlist.getFormattedPlayTime());
        System.out.println("=".repeat(60));
    }

    public void playSong(Song song) throws InterruptedException {
        System.out.println("\n▶ Now Playing:");
        System.out.println("Title: " + song.getTitle());
        System.out.println("Artist: " + song.getArtist());
        System.out.println("Album: " + song.getAlbum());
        System.out.println("Duration: " + song.getDuration());
        
        // Simulate playing with Thread.sleep (1 second per 30 seconds of song)
        int sleepTime = Math.min(2000, song.getDurationInSeconds() * 1000 / 30);
        Thread.sleep(sleepTime);
        
        System.out.println("✓ Song completed!");
    }

    public void displayUserPlaylists(Map<String, Playlist> userPlaylists) {
        if (userPlaylists.isEmpty()) {
            System.out.println("No playlists created yet.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(80));
        System.out.printf("%-30s | %-15s | %-15s%n", "PLAYLIST NAME", "SONG COUNT", "TOTAL DURATION");
        System.out.println("-".repeat(80));
        
        for (Playlist playlist : userPlaylists.values()) {
            System.out.printf("%-30s | %-15d | %-15s%n", 
                    playlist.getName(), 
                    playlist.getSongCount(), 
                    playlist.getFormattedPlayTime());
        }
        System.out.println("=".repeat(80));
    }
}