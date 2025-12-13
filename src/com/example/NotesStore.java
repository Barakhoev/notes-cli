package com.example;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class NotesStore {
    private static final String DATA_DIR = "data";
    private static final String FILE_PATH = DATA_DIR + "/notes.csv";
    
    public NotesStore() {
        initStorage();
    }

    private void initStorage() {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
            File f = new File(FILE_PATH);
            if (!f.exists()) {
                f.createNewFile();
            }
        } catch (IOException e) {
            System.err.println("Error initializing storage: " + e.getMessage());
        }
    }

    public int getNextId() {
        List<String> lines = readAll();
        int max = 0;
        for (String line : lines) {
            String[] parts = line.split(";", 2);
            if (parts.length > 0 && !line.trim().isEmpty()) {
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    if (id > max) max = id;
                } catch (NumberFormatException ignored) {}
            }
        }
        return max + 1;
    }

    public void add(String text) {
        if (text == null || text.trim().isEmpty()) {
            System.err.println("Cannot add empty note");
            return;
        }
        
        int id = getNextId();
        String record = id + ";" + text.trim();
        try (FileWriter fw = new FileWriter(FILE_PATH, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(record);
        } catch (IOException e) {
            System.err.println("Error writing note: " + e.getMessage());
        }
    }

    public List<String> readAll() {
        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));
            List<String> result = new ArrayList<>();
            for (String line : lines) {
                if (line != null && !line.trim().isEmpty()) {
                    result.add(line);
                }
            }
            return result;
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public boolean removeById(int idToRemove) {
        List<String> lines = readAll();
        boolean removed = false;
        List<String> updated = new ArrayList<>();
        
        for (String line : lines) {
            if (line == null || line.trim().isEmpty()) {
                continue;
            }
            
            String[] parts = line.split(";", 2);
            if (parts.length == 0) continue;

            try {
                int id = Integer.parseInt(parts[0].trim());
                if (id == idToRemove) {
                    removed = true;
                    continue;
                }
            } catch (NumberFormatException ignored) {}
            
            updated.add(line);
        }

        try {
            Files.write(Paths.get(FILE_PATH), updated);
        } catch (IOException e) {
            System.err.println("Error updating file: " + e.getMessage());
        }
        
        return removed;
    }

    public int count() {
        return readAll().size();
    }
}