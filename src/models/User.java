
package models;

import java.util.HashMap;
import java.util.Map;

public class User {
    private String username;
    private String password;
    private Map<String, Playlist> playlists;
    private boolean isLoggedIn;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.playlists = new HashMap<>();
        this.isLoggedIn = false;
    }

    public boolean authenticate(String password) {
        return this.password.equals(password);
    }

    public void login() {
        this.isLoggedIn = true;
    }

    public void logout() {
        this.isLoggedIn = false;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

 // In User.java - Update createPlaylist() method:

    public void createPlaylist(String playlistName) {
        if (playlistName != null && !playlistName.trim().isEmpty()) {
            if (!playlists.containsKey(playlistName)) {
                Playlist newPlaylist = new Playlist(playlistName);
                playlists.put(playlistName, newPlaylist);
            }
        }
    }

    public void deletePlaylist(String playlistName) {
        playlists.remove(playlistName);
    }

    public Playlist getPlaylist(String playlistName) {
        return playlists.get(playlistName);
    }

    public Map<String, Playlist> getAllPlaylists() {
        return new HashMap<>(playlists);
    }

    public void addPlaylist(Playlist playlist) {
        playlists.put(playlist.getName(), playlist);
    }

    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}