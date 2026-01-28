// Main.java (Complete with all fixes)
import services.*;
import models.*;
import exceptions.*;
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static UserManager userManager;
    private static MusicLibrary musicLibrary;
    private static PlaylistManager playlistManager;
    
    public static void main(String[] args) {
        initializeServices();
        showMainMenu();
    }
    
    private static void initializeServices() {
        userManager = new UserManager();
        musicLibrary = new MusicLibrary();
        playlistManager = new PlaylistManager(musicLibrary);
    }
    
    private static void showMainMenu() {
        while (true) {
            clearScreen();
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║        WELCOME TO MYSPOTIFY          ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Register                         ║");
            System.out.println("║  2. Login                            ║");
            System.out.println("║  3. Browse Music Library             ║");
            System.out.println("║  4. Exit                             ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("\nEnter your choice (1-4): ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        registerUser();
                        break;
                    case 2:
                        loginUser();
                        break;
                    case 3:
                        browseLibrary();
                        break;
                    case 4:
                        System.out.println("Thank you for using MySpotify! Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                        pressEnterToContinue();
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                pressEnterToContinue();
            }
        }
    }
    
    private static void registerUser() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            REGISTRATION              ║");
        System.out.println("╚══════════════════════════════════════╝\n");
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        try {
            userManager.register(username, password);
        } catch (AuthenticationException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
        
        pressEnterToContinue();
    }
    
    private static void loginUser() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║               LOGIN                  ║");
        System.out.println("╚══════════════════════════════════════╝\n");
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        try {
            userManager.login(username, password);
            if (userManager.isUserLoggedIn()) {
                showUserDashboard();
            }
        } catch (AuthenticationException e) {
            System.out.println("Login failed: " + e.getMessage());
            pressEnterToContinue();
        }
    }
    
    private static void showUserDashboard() {
        while (userManager.isUserLoggedIn()) {
            clearScreen();
            User currentUser = userManager.getCurrentUser();
            
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.printf("║          WELCOME, %-30s ║%n", currentUser.getUsername().toUpperCase());
            System.out.println("╠══════════════════════════════════════════════════════╣");
            System.out.println("║  1. Browse Music Library                             ║");
            System.out.println("║  2. Create Playlist                                  ║");
            System.out.println("║  3. View My Playlists                                ║");
            System.out.println("║  4. Manage Playlist                                  ║");
            System.out.println("║  5. Search Songs                                     ║");
            System.out.println("║  6. Play Playlist                                    ║");
            System.out.println("║  7. Logout                                           ║");
            System.out.println("╚══════════════════════════════════════════════════════╝");
            System.out.print("\nEnter your choice (1-7): ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        browseLibrary();
                        break;
                    case 2:
                        createPlaylist();
                        break;
                    case 3:
                        viewPlaylists();
                        break;
                    case 4:
                        managePlaylist();
                        break;
                    case 5:
                        searchSongs();
                        break;
                    case 6:
                        playPlaylist();
                        break;
                    case 7:
                        userManager.logout();
                        System.out.println("Logged out successfully!");
                        pressEnterToContinue();
                        return;
                    default:
                        System.out.println("Invalid choice!");
                        pressEnterToContinue();
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                pressEnterToContinue();
            }
        }
    }
    
    private static void browseLibrary() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         MUSIC LIBRARY                ║");
        System.out.println("╚══════════════════════════════════════╝\n");
        
        musicLibrary.displayAllSongs();
        pressEnterToContinue();
    }
    
    private static void createPlaylist() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         CREATE PLAYLIST              ║");
        System.out.println("╚══════════════════════════════════════╝\n");
        
        User currentUser = userManager.getCurrentUser();
        System.out.print("Enter playlist name: ");
        String playlistName = scanner.nextLine().trim();
        
        // Direct creation using User class
        if (playlistName.isEmpty()) {
            System.out.println("Error: Playlist name cannot be empty!");
        } else if (currentUser.getPlaylist(playlistName) != null) {
            System.out.println("Error: Playlist '" + playlistName + "' already exists!");
        } else {
            currentUser.createPlaylist(playlistName);
            System.out.println("Playlist '" + playlistName + "' created successfully!");
        }
        
        pressEnterToContinue();
    }
    
    private static void viewPlaylists() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         MY PLAYLISTS                 ║");
        System.out.println("╚══════════════════════════════════════╝\n");
        
        User currentUser = userManager.getCurrentUser();
        Map<String, Playlist> playlists = currentUser.getAllPlaylists();
        
        if (playlists.isEmpty()) {
            System.out.println("No playlists created yet.");
        } else {
            System.out.println("\n" + "=".repeat(80));
            System.out.printf("%-30s | %-15s | %-15s%n", "PLAYLIST NAME", "SONG COUNT", "TOTAL DURATION");
            System.out.println("-".repeat(80));
            
            for (Playlist playlist : playlists.values()) {
                System.out.printf("%-30s | %-15d | %-15s%n", 
                        playlist.getName(), 
                        playlist.getSongCount(), 
                        playlist.getFormattedPlayTime());
            }
            System.out.println("=".repeat(80));
        }
        
        pressEnterToContinue();
    }
    
    private static void managePlaylist() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         MANAGE PLAYLIST              ║");
        System.out.println("╚══════════════════════════════════════╝\n");
        
        User currentUser = userManager.getCurrentUser();
        Map<String, Playlist> playlists = currentUser.getAllPlaylists();
        
        if (playlists.isEmpty()) {
            System.out.println("No playlists available. Create one first!");
            pressEnterToContinue();
            return;
        }
        
        System.out.println("Your Playlists:");
        int i = 1;
        for (String name : playlists.keySet()) {
            System.out.println(i + ". " + name);
            i++;
        }
        
        System.out.print("\nSelect playlist number: ");
        int playlistNum;
        try {
            playlistNum = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            pressEnterToContinue();
            return;
        }
        
        if (playlistNum < 1 || playlistNum > playlists.size()) {
            System.out.println("Invalid selection!");
            pressEnterToContinue();
            return;
        }
        
        String playlistName = (String) playlists.keySet().toArray()[playlistNum - 1];
        
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  1. Add Song                         ║");
        System.out.println("║  2. Remove Song                      ║");
        System.out.println("║  3. Rename Playlist                  ║");
        System.out.println("║  4. Delete Playlist                  ║");
        System.out.println("║  5. View Playlist Songs              ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("\nEnter choice: ");
        
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            pressEnterToContinue();
            return;
        }
        
        try {
            switch (choice) {
                case 1:
                    System.out.print("Enter song title to add: ");
                    String songTitle = scanner.nextLine().trim();
                    if (songTitle.isEmpty()) {
                        System.out.println("Error: Song title cannot be empty!");
                        break;
                    }
                    playlistManager.addSongToPlaylist(songTitle, playlistName, playlists);
                    break;
                    
                case 2:
                    System.out.print("Enter song title to remove: ");
                    String removeSongTitle = scanner.nextLine().trim();
                    if (removeSongTitle.isEmpty()) {
                        System.out.println("Error: Song title cannot be empty!");
                        break;
                    }
                    playlistManager.removeSongFromPlaylist(removeSongTitle, playlistName, playlists);
                    break;
                    
                case 3:
                    System.out.print("Enter new playlist name: ");
                    String newName = scanner.nextLine().trim();
                    
                    // Validate new name
                    if (newName.isEmpty()) {
                        System.out.println("Error: Playlist name cannot be empty!");
                        break;
                    }
                    
                    // Check if new name already exists (excluding current playlist)
                    if (playlists.containsKey(newName) && !newName.equals(playlistName)) {
                        System.out.println("Error: Playlist '" + newName + "' already exists!");
                        break;
                    }
                    
                    // Don't do anything if same name
                    if (newName.equals(playlistName)) {
                        System.out.println("Playlist name is already '" + playlistName + "'!");
                        break;
                    }
                    
                    try {
                        playlistManager.renamePlaylist(playlistName, newName, playlists);
                        // Update user's playlist map
                        Playlist playlist = playlists.remove(playlistName);
                        currentUser.deletePlaylist(playlistName);
                        currentUser.addPlaylist(playlist);
                    } catch (PlaylistException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                    
                case 4:
                    playlistManager.deletePlaylist(playlistName, playlists);
                    currentUser.deletePlaylist(playlistName);
                    break;
                    
                case 5:
                    viewPlaylistSongs(playlistName, playlists);
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        } catch (PlaylistException | SongException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        pressEnterToContinue();
    }
    
    private static void viewPlaylistSongs(String playlistName, Map<String, Playlist> playlists) {
        Playlist playlist = playlists.get(playlistName);
        if (playlist == null) {
            System.out.println("Playlist not found!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(120));
        System.out.println("PLAYLIST: " + playlistName.toUpperCase());
        System.out.println("Total Songs: " + playlist.getSongCount());
        System.out.println("Total Duration: " + playlist.getFormattedPlayTime());
        System.out.println("=".repeat(120));
        
        if (playlist.getSongs().isEmpty()) {
            System.out.println("No songs in playlist.");
        } else {
            System.out.printf("%-25s | %-20s | %-20s | %-15s | %s%n", 
                    "TITLE", "ARTIST", "ALBUM", "GENRE", "DURATION");
            System.out.println("-".repeat(120));
            
            for (Song song : playlist.getSongs()) {
                System.out.println(song);
            }
        }
        System.out.println("=".repeat(120));
    }
    
    private static void searchSongs() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           SEARCH SONGS               ║");
        System.out.println("╚══════════════════════════════════════╝\n");
        
        System.out.println("Search by:");
        System.out.println("1. Title");
        System.out.println("2. Artist");
        System.out.println("3. Genre");
        System.out.print("\nEnter choice: ");
        
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            pressEnterToContinue();
            return;
        }
        
        System.out.print("Enter search term: ");
        String term = scanner.nextLine().trim();
        
        if (term.isEmpty()) {
            System.out.println("Search term cannot be empty!");
            pressEnterToContinue();
            return;
        }
        
        List<Song> results = new ArrayList<>();
        
        switch (choice) {
            case 1:
                results = musicLibrary.searchByTitle(term);
                break;
            case 2:
                results = musicLibrary.searchByArtist(term);
                break;
            case 3:
                results = musicLibrary.searchByGenre(term);
                break;
            default:
                System.out.println("Invalid choice!");
                pressEnterToContinue();
                return;
        }
        
        displaySearchResults(results);
        pressEnterToContinue();
    }
    
    private static void displaySearchResults(List<Song> songs) {
        if (songs.isEmpty()) {
            System.out.println("No songs found!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(120));
        System.out.printf("%-25s | %-20s | %-20s | %-15s | %s%n", 
                "TITLE", "ARTIST", "ALBUM", "GENRE", "DURATION");
        System.out.println("-".repeat(120));
        
        for (Song song : songs) {
            System.out.println(song);
        }
        System.out.println("=".repeat(120));
        System.out.println("Found " + songs.size() + " song(s)");
    }
    
    private static void playPlaylist() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           PLAY PLAYLIST              ║");
        System.out.println("╚══════════════════════════════════════╝\n");
        
        User currentUser = userManager.getCurrentUser();
        Map<String, Playlist> playlists = currentUser.getAllPlaylists();
        
        if (playlists.isEmpty()) {
            System.out.println("No playlists available. Create one first!");
            pressEnterToContinue();
            return;
        }
        
        System.out.println("Select playlist to play:");
        int i = 1;
        for (String name : playlists.keySet()) {
            System.out.println(i + ". " + name);
            i++;
        }
        
        System.out.print("\nEnter playlist number: ");
        int playlistNum;
        try {
            playlistNum = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            pressEnterToContinue();
            return;
        }
        
        if (playlistNum < 1 || playlistNum > playlists.size()) {
            System.out.println("Invalid selection!");
            pressEnterToContinue();
            return;
        }
        
        String playlistName = (String) playlists.keySet().toArray()[playlistNum - 1];
        
        try {
            playlistManager.playPlaylist(playlistName, playlists);
        } catch (PlaylistException | InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        pressEnterToContinue();
    }
    
    private static void clearScreen() {
        // Clear console screen
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    private static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}