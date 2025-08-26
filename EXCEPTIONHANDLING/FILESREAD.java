package EXCEPTIONHANDLING;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class FILESREAD {
     public static void main(String[] args) {
        String filePath = "mahtab_12221727.txt";  // Replace with your file path
        
        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));
            for (String line : lines) {
                System.out.println(line);  // Process each line
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
