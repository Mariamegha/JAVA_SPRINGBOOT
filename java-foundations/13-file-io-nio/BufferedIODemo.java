import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates buffered character-based text input and output.
 */
public class BufferedIODemo {
    public static boolean demonstrate(Path outputDirectory) throws IOException {
        Path directory = outputDirectory.resolve("buffered");
        Files.createDirectories(directory);
        Path file = directory.resolve("lines.txt");

        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            writer.write("Buffered first line");
            writer.newLine();
            writer.write("Buffered second line");
            writer.newLine();
        }

        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8,
                StandardOpenOption.APPEND)) {
            writer.write("Buffered appended line");
            writer.newLine();
        }

        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }

        System.out.println("Lines read: " + lines);
        return lines.equals(List.of(
                "Buffered first line", "Buffered second line", "Buffered appended line"));
    }
}
