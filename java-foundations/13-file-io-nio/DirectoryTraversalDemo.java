import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

/**
 * Demonstrates listing one directory and recursively walking a tree.
 */
public class DirectoryTraversalDemo {
    public static boolean demonstrate(Path outputDirectory) throws IOException {
        Path root = outputDirectory.resolve("traversal");
        Path nested = root.resolve("nested");
        Files.createDirectories(nested);
        Files.writeString(root.resolve("alpha.txt"), "alpha");
        Files.writeString(nested.resolve("beta.txt"), "beta");

        List<Path> immediateChildren;
        try (Stream<Path> entries = Files.list(root)) {
            immediateChildren = entries.map(path -> path.getFileName())
                    .sorted()
                    .toList();
        }

        List<String> walkedPaths;
        try (Stream<Path> paths = Files.walk(root)) {
            walkedPaths = paths.map(root::relativize)
                    .map(Path::toString)
                    .sorted()
                    .toList();
        }

        System.out.println("Files.list() immediate entries: " + immediateChildren);
        System.out.println("Files.walk() tree entries: " + walkedPaths);
        return immediateChildren.size() == 2 && walkedPaths.size() == 4;
    }
}
