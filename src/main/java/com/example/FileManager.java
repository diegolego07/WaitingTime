package com.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;

public class FileManager {
    private final String filePath;
    private final Gson gson;

    public FileManager(String filePath) {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.filePath = filePath;
    }

    public User loadPlaylist() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            return gson.fromJson(reader, User.class);
        } 
        catch (JsonIOException e) {
            System.err.println("JSON error: " + e.getMessage());
        }
        catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
        }

        return null;
    }

    public void saveUser(User user) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            gson.toJson(user, writer);
        } 
        catch (JsonIOException e) {
            System.err.println("JSON error: " + e.getMessage());
        }
        catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
        }
    }
}
