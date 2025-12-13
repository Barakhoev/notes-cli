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
            System.out.println("Error initializing storage: " + e.getMessage());
        }
    }

    public int getNextId() {
        List<String> lines = readAll();
        int max = 0;
        for (String line : lines) {
            String[] parts = line.split(";", 2);
            if (parts.length > 0) {
                try {
                    int id = Integer.parseInt(parts[0]);
                    if (id > max) max = id;
                } catch (NumberFormatException ignored) {}
            }
        }
        return max + 1;
    }

    public void add(String text) {
        int id = getNextId();
        String record = id + ";" + text;
        try (FileWriter fw = new FileWriter(FILE_PATH, true)) {
            fw.write(record + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Error writing note: " + e.getMessage());
        }
    }

    public List<String> readAll() {
        try {
            return Files.readAllLines(Paths.get(FILE_PATH));
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}