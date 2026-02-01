package com.example;

public class Main {
    public static void main(String[] args) {
        FileManager fileManager = new FileManager("playlist.json");
        User user = new User("Diego", "Musicona");

        Song song1 = new Song("Lario", "Lazza", 3.33f);
        Song song2 = new Song("Davide e Golia", "Kid Yugi", 3.42f);

        user.addSong(song1);
        user.addSong(song2);

        fileManager.saveUser(user);
    }
}