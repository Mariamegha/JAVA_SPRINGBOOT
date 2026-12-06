import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Demonstrates copying, moving and deleting files with Files.
 */
public class CopyMoveDeleteDemo {
    public static boolean demonstrate(Path outputDirectory) throws IOException {
        Path directory = outputDirectory.resolve("copy-move-delete");
        Files.createDirectories(directory);
        Path source = directory.resolve("source.txt");
        Path copied = directory.resolve("copied.txt");
        Path moved = directory.resolve("moved.txt");

        Files.writeString(source, "A file managed by the copy/move demo.");
        Files.copy(source, copied, StandardCopyOption.REPLACE_EXISTING);
        Files.move(copied, moved, StandardCopyOption.REPLACE_EXISTING);
        Files.delete(source);
        boolean deleted = Files.deleteIfExists(moved);
        boolean alreadyAbsent = !Files.deleteIfExists(moved);

        System.out.println("Source deleted with delete(): " + Files.notExists(source));
        System.out.println("Moved file deleted with deleteIfExists(): " + deleted);
        System.out.println("Second deleteIfExists() reports absent: " + alreadyAbsent);
        return deleted && alreadyAbsent && Files.notExists(source)
                && Files.notExists(copied) && Files.notExists(moved);
    }
}
