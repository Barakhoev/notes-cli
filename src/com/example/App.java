package com.example;

import java.util.List;

public class App {

    public static void main(String[] args) {
        String cmd = null;
        String text = null;

        for (String arg : args) {
            if (arg.startsWith("--cmd=")) {
                cmd = arg.substring("--cmd=".length());
            } else if (arg.startsWith("--text=")) {
                text = arg.substring("--text=".length())
                        .replaceAll("^\"|\"$", "");
            }
        }

        NotesStore store = new NotesStore();

        if (cmd == null) {
            System.out.println("No command");
            return;
        }

        switch (cmd) {
            case "add":
                if (text == null || text.isEmpty()) {
                    System.out.println("Empty text");
                    return;
                }
                store.add(text);
                break;

            case "list":
                List<String> notes = store.readAll();
                if (notes.isEmpty()) {
                    System.out.println("(empty)");
                } else {
                    for (String n : notes) {
                        System.out.println(n);
                    }
                }
                break;

            default:
                System.out.println("Unknown command");
        }
    }
}