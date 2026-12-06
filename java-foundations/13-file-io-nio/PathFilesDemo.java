import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Demonstrates Path composition and common Files operations.
 */
public class PathFilesDemo {
    public static boolean demonstrate(Path outputDirectory) throws IOException {
        Path nestedDirectory = outputDirectory.resolve("path-files")
                .resolve("reports")
                .resolve("2026");
        Files.createDirectories(nestedDirectory);

        Path file = nestedDirectory.resolve("summary.txt");
        if (Files.notExists(file)) {
            Files.createFile(file);
        }

        Path normalized = file.normalize();
        System.out.println("Path: " + file);
        System.out.println("Parent: " + file.getParent());
        System.out.println("Normalized path: " + normalized);
        System.out.println("Directory exists: " + Files.isDirectory(nestedDirectory));
        System.out.println("File exists: " + Files.exists(file));

        return normalized.equals(file) && Files.isDirectory(nestedDirectory)
                && Files.isRegularFile(file);
    }
}
