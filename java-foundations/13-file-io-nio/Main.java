import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Runs the Day 13 Java File I/O and NIO demonstrations.
 */
public class Main {
    public static void main(String[] args) {
        Path outputDirectory = Path.of("output", "data");
        try {
            Files.createDirectories(outputDirectory);

            heading("1. File basics");
            check(FileBasicsDemo.demonstrate(outputDirectory),
                    "File can create and inspect a nested directory and file");

            heading("2. Path and Files");
            check(PathFilesDemo.demonstrate(outputDirectory),
                    "Path and Files create nested directories and inspect paths");

            heading("3. Text read, write and append");
            check(TextReadWriteDemo.demonstrate(outputDirectory),
                    "Files.writeString, append options and readString work");

            heading("4. Buffered text I/O");
            check(BufferedIODemo.demonstrate(outputDirectory),
                    "BufferedWriter and BufferedReader write and read lines");

            heading("5. Byte stream copying");
            check(ByteStreamDemo.demonstrate(outputDirectory),
                    "A buffered byte stream copy preserves file contents");

            heading("6. Copy, move and delete");
            check(CopyMoveDeleteDemo.demonstrate(outputDirectory),
                    "Files copy, move, delete and deleteIfExists work");

            heading("7. Directory traversal");
            check(DirectoryTraversalDemo.demonstrate(outputDirectory),
                    "Files.list and Files.walk enumerate the expected entries");

            heading("8. Serialization");
            check(SerializationDemo.demonstrate(outputDirectory),
                    "A serializable object can be written and read back");

            System.out.println(
                    "\nAll Day 13 demonstrations and checks completed successfully.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Day 13 file I/O demonstration failed: " + e.getMessage());
            throw new IllegalStateException("Day 13 demonstration could not complete", e);
        }
    }

    private static void heading(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError("Check failed: " + description);
        }
        System.out.println("PASS: " + description);
    }
}
