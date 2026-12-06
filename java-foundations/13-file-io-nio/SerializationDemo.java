import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Demonstrates Java object serialization for a simple local example.
 */
public class SerializationDemo {
    public static boolean demonstrate(Path outputDirectory)
            throws IOException, ClassNotFoundException {
        Path directory = outputDirectory.resolve("serialization");
        Files.createDirectories(directory);
        Path file = directory.resolve("note.ser");
        SerializableNote note = new SerializableNote("NIO", 13);

        try (ObjectOutputStream output =
                     new ObjectOutputStream(Files.newOutputStream(file))) {
            output.writeObject(note);
        }

        SerializableNote restored;
        try (ObjectInputStream input =
                     new ObjectInputStream(Files.newInputStream(file))) {
            Object value = input.readObject();
            if (!(value instanceof SerializableNote)) {
                throw new IOException("Serialized file did not contain a SerializableNote");
            }
            restored = (SerializableNote) value;
        }

        System.out.println("Restored object: " + restored);
        System.out.println(
                "Security warning: never deserialize data from an untrusted source.");
        return note.equals(restored);
    }

    private static final class SerializableNote implements Serializable {
        private static final long serialVersionUID = 1L;

        private final String topic;
        private final int day;

        private SerializableNote(String topic, int day) {
            this.topic = topic;
            this.day = day;
        }

        @Override
        public boolean equals(Object other) {
            if (!(other instanceof SerializableNote)) {
                return false;
            }
            SerializableNote note = (SerializableNote) other;
            return day == note.day && topic.equals(note.topic);
        }

        @Override
        public int hashCode() {
            return 31 * topic.hashCode() + day;
        }

        @Override
        public String toString() {
            return "SerializableNote{topic='" + topic + "', day=" + day + "}";
        }
    }
}
