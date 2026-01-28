// services/MusicLibrary.java
package services;

import models.Song;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MusicLibrary {
    private List<Song> songs;

    public MusicLibrary() {
        songs = new ArrayList<>();
        initializeLibrary();
    }

    private void initializeLibrary() {
        // Add Indian songs
        songs.add(new Song("Tum Hi Ho", "Arijit Singh", "Aashiqui 2", "Romantic", "4:22"));
        songs.add(new Song("Chaiyya Chaiyya", "Sukhwinder Singh", "Dil Se", "Bollywood", "4:49"));
        songs.add(new Song("Senorita", "Vishal-Shekhar", "Zindagi Na Milegi Dobara", "Bollywood", "3:41"));
        songs.add(new Song("Ghungroo", "Arijit Singh", "War", "Bollywood", "5:02"));
        songs.add(new Song("Malang", "Ved Sharma", "Malang", "Bollywood", "4:47"));
        songs.add(new Song("Lut Gaye", "Jubin Nautiyal", "Lut Gaye", "Romantic", "3:48"));
        songs.add(new Song("Dilbar", "Neha Kakkar", "Satyameva Jayate", "Bollywood", "3:04"));
        songs.add(new Song("Tera Ban Jaunga", "Tulsi Kumar", "Kabir Singh", "Romantic", "3:56"));
        songs.add(new Song("Makhna", "Tanishk Bagchi", "Drive", "Bollywood", "3:02"));
        songs.add(new Song("Garmi", "Neha Kakkar", "Street Dancer 3D", "Bollywood", "3:02"));
        songs.add(new Song("Bekhayali", "Sachet Tandon", "Kabir Singh", "Sad", "6:10"));
        songs.add(new Song("Tum Se Hi", "Mohit Chauhan", "Jab We Met", "Romantic", "5:20"));
        songs.add(new Song("Ae Dil Hai Mushkil", "Arijit Singh", "Ae Dil Hai Mushkil", "Sad", "4:29"));
        songs.add(new Song("Radha", "Shashwat Singh", "Student of the Year 2", "Romantic", "4:32"));
        songs.add(new Song("Illegal Weapon", "Garry Sandhu", "Street Dancer 3D", "Punjabi", "3:08"));
    }

    public List<Song> getAllSongs() {
        return new ArrayList<>(songs);
    }

    public List<Song> searchByTitle(String title) {
        return songs.stream()
                .filter(song -> song.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Song> searchByArtist(String artist) {
        return songs.stream()
                .filter(song -> song.getArtist().toLowerCase().contains(artist.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Song> searchByGenre(String genre) {
        return songs.stream()
                .filter(song -> song.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }

    public Song findSongByTitle(String title) {
        return songs.stream()
                .filter(song -> song.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    public void displayAllSongs() {
        System.out.println("\n" + "=".repeat(120));
        System.out.printf("%-25s | %-20s | %-20s | %-15s | %s%n", 
                "TITLE", "ARTIST", "ALBUM", "GENRE", "DURATION");
        System.out.println("-".repeat(120));
        
        for (Song song : songs) {
            System.out.println(song);
        }
        System.out.println("=".repeat(120));
    }
}