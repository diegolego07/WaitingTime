package com.example;

public class User {
    private final String username;
    private final Playlist playlist;

    public User(String username, String playlistName) {
        this.username = username;
        this.playlist = createPlaylist(playlistName);
    }

    public String getUsername() {
        return username;
    }

    public Playlist getPlaylist() {
        return playlist;
    }

    public final Playlist createPlaylist(String name) {
        return new Playlist(name);
    }

    public void addSong(Song song) {
        playlist.getSongs().add(song);
    }
}
