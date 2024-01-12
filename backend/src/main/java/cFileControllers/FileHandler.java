package cFileControllers;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {
    public static void writeToFile(String fileName, String content) {
        try {
            // Get the directory path from the full file path
            String directoryPath = new File(fileName).getParent();

            // Create the directory if it doesn't exist
            File directory = new File(directoryPath);
            if (!directory.exists()) {
                if (directory.mkdirs()) {
                    System.out.println("Directory created: " + directoryPath);
                } else {
                    System.err.println("Failed to create directory: " + directoryPath);
                    return; // Don't proceed with writing the file if directory creation fails
                }
            }

            // Now proceed to write the file
            try (FileWriter writer = new FileWriter(fileName)) {
                writer.write(content);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}