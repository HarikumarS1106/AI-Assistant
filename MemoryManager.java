import java.io.*;
import java.util.*;

// Manages storing, loading, displaying and searching memories
public class MemoryManager {

    // Stores all Memory objects
    private ArrayList<Memory> memories;

    // File used for permanent memory storage
    private final String fileName = "memory.txt";

    // Constructor
    public MemoryManager() {
        memories = new ArrayList<>();
        loadMemory();
    }

    // Adds a new memory
    public void addMemory(String information, String category) {

        Memory memory = new Memory(information, category);
        memories.add(memory);
        saveMemory(memory);

        System.out.println("Memory saved successfully.");
    }

    // Saves memory permanently into the file
    private void saveMemory(Memory memory) {

        try {
            FileWriter writer = new FileWriter(fileName, true);

            writer.write(memory.getCategory() + "|" +
                         memory.getInformation() + "\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving memory.");
        }
    }

    // Clears all memories from both ArrayList and file
    public void clearAllMemories() {

        memories.clear();

        try {
            FileWriter writer = new FileWriter(fileName, false);
            writer.close();

            System.out.println("All memories cleared.");

        } catch (IOException e) {
            System.out.println("Error clearing memories.");
        }
    }

    // Loads previously saved memories when the program starts
    private void loadMemory() {

        try {
            File file = new File(fileName);

            if (!file.exists()) {
                file.createNewFile();
                return;
            }

            BufferedReader reader = new BufferedReader(
                    new FileReader(file)
            );

            String line;

            while ((line = reader.readLine()) != null) {

                // Separates category and information
                String[] parts = line.split("\\|", 2);

                if (parts.length == 2) {
                    memories.add(
                        new Memory(parts[1], parts[0])
                    );
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error loading memory.");
        }
    }

    // Displays all stored memories
    public void showMemories() {

        if (memories.isEmpty()) {
            System.out.println("No memories stored.");
            return;
        }

        System.out.println("\n--- Stored Memories ---");

        for (Memory memory : memories) {
            System.out.println(memory);
        }
    }

    // Searches memories using keywords
    public void searchMemory(String query) {

        // Converts query to lowercase and removes special characters
        query = query.toLowerCase()
                     .replaceAll("[^a-zA-Z0-9 ]", "");

        String[] words = query.split("\\s+");

        boolean found = false;

        // Checks every stored memory
        for (Memory memory : memories) {

            String information =
                    memory.getInformation().toLowerCase();

            int matches = 0;

            // Checks whether query words exist in the memory
            for (String word : words) {

                if (word.length() > 2 &&
                    information.contains(word)) {

                    matches++;
                }
            }

            if (matches > 0) {

                System.out.println(memory);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No related memory found.");
        }
    }
}