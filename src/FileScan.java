import javax.swing.*;
import java.io.*;
import java.nio.file.*;

public class FileScan {

    public static void main(String[] args) {

        File selectedFile;

        // Check for command-line arguments
        if (args.length > 0) {

            // Use the file name provided as an argument
            selectedFile = new File(args[0]);

            // If file is not in current directory, check src
            if (!selectedFile.exists()) {
                selectedFile = new File("src", args[0]);
            }

        }
        else {

            // No argument: open JFileChooser
            JFileChooser chooser = new JFileChooser();

            File workingDirectory = new File(
                    System.getProperty("user.dir"), "src"
            );

            if (!workingDirectory.exists()) {
                workingDirectory =
                        new File(System.getProperty("user.dir"));
            }

            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null)
                    == JFileChooser.APPROVE_OPTION) {

                selectedFile = chooser.getSelectedFile();

            }
            else {
                System.out.println("No file selected.");
                return;
            }
        }

        // Check that the file exists
        if (!selectedFile.isFile()) {
            System.out.println("File not found: "
                    + selectedFile.getPath());
            return;
        }

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        // Read the file
        try {

            Path file = selectedFile.toPath();

            BufferedReader reader = Files.newBufferedReader(file);

            String line;

            while ((line = reader.readLine()) != null) {

                lineCount++;

                // Display each line
                System.out.println(line);

                // Count characters
                charCount += line.length();

                // Count words
                if (!line.trim().isEmpty()) {

                    String[] words = line.trim().split("\\s+");
                    wordCount += words.length;
                }
            }

            reader.close();

            // Display summary
            System.out.println("\n=== File Summary ===");
            System.out.println("File Name: "
                    + selectedFile.getName());
            System.out.println("Number of Lines: " + lineCount);
            System.out.println("Number of Words: " + wordCount);
            System.out.println("Number of Characters: " + charCount);

        }
        catch (IOException e) {
            System.out.println("Error reading file: "
                    + e.getMessage());
        }
    }
}
