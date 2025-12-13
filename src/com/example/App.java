package com.example;

import java.util.List;

public class App {

    public static void main(String[] args) {
        String cmd = null;
        String text = null;
        Integer id = null;

        for (String arg : args) {
            if (arg.startsWith("--cmd=")) {
                cmd = arg.substring("--cmd=".length());
            } else if (arg.startsWith("--text=")) {
                text = arg.substring("--text=".length())
                        .replaceAll("^\"|\"$", "");
            } else if (arg.startsWith("--id=")) {
                try {
                    id = Integer.parseInt(arg.substring("--id=".length()));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid id");
                    return;
                }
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

            case "rm":
                if (id == null) {
                    System.out.println("No id");
                    return;
                }
                boolean removed = store.removeById(id);
                if (!removed) {
                    System.out.println("Not found");
                }
                break;

            case "count":
                System.out.println(store.count());
                break;

            default:
                System.out.println("Unknown command");
        }
    }
}