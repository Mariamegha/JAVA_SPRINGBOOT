import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

/**
 * Demonstrates basic operations with the legacy java.io.File class.
 */
public class FileBasicsDemo {
    public static boolean demonstrate(Path outputDirectory) throws IOException {
        File nestedDirectory = outputDirectory.resolve("file-basics")
                .resolve("nested").toFile();
        if (!nestedDirectory.mkdirs() && !nestedDirectory.isDirectory()) {
            throw new IOException("Could not create directory: " + nestedDirectory);
        }

        File file = new File(nestedDirectory, "notes.txt");
        boolean created = file.createNewFile();
        if (!created && !file.isFile()) {
            throw new IOException("Could not create file: " + file);
        }

        System.out.println("File path: " + file.getAbsolutePath());
        System.out.println("Nested directory exists: " + nestedDirectory.isDirectory());
        System.out.println("File exists: " + file.exists() + ", newly created: " + created);
        return nestedDirectory.isDirectory() && file.isFile();
    }
}
