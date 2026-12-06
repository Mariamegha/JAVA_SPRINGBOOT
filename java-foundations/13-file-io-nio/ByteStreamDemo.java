import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

/**
 * Demonstrates copying bytes between streams with a reusable buffer.
 */
public class ByteStreamDemo {
    public static boolean demonstrate(Path outputDirectory) throws IOException {
        Path directory = outputDirectory.resolve("byte-streams");
        Files.createDirectories(directory);
        Path source = directory.resolve("source.bin");
        Path copy = directory.resolve("copy.bin");
        byte[] expected = {0, 1, 2, 3, 10, 20, 30, 40, 100, -1};
        Files.write(source, expected);

        try (InputStream input = Files.newInputStream(source);
             OutputStream output = Files.newOutputStream(copy, StandardOpenOption.CREATE,
                     StandardOpenOption.TRUNCATE_EXISTING)) {
            byte[] buffer = new byte[4];
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }
        }

        byte[] actual = Files.readAllBytes(copy);
        System.out.println("Bytes copied: " + actual.length);
        return Arrays.equals(expected, actual);
    }
}
