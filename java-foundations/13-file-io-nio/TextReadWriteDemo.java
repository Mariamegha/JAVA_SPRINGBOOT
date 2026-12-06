import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Demonstrates UTF-8 text writing, appending and reading with Files.
 */
public class TextReadWriteDemo {
    public static boolean demonstrate(Path outputDirectory) throws IOException {
        Path directory = outputDirectory.resolve("text");
        Files.createDirectories(directory);
        Path file = directory.resolve("journal.txt");

        Files.writeString(file, "First line\n", StandardCharsets.UTF_8);
        Files.writeString(file, "Appended line\n", StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);

        String content = Files.readString(file, StandardCharsets.UTF_8);
        System.out.println(content);
        return content.equals("First line\nAppended line\n");
    }
}
