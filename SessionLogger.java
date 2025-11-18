package gym;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;

/**
 * Simple I/O logging class to write session info to a file.
 * Demonstrates requirement #8 (I/O/File Handling).
 */
public class SessionLogger {
    private final String filePath;
    public SessionLogger(String path) { this.filePath = path; }

    // Write a log line to file
    public void logSession(String entry) {
        try (FileWriter fw = new FileWriter(filePath, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(entry);
        } catch (Exception e) {
            System.err.println("Failed to write log: " + e.getMessage());
        }
    }
}
