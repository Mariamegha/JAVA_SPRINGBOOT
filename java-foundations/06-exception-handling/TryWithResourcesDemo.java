/**
 * Demonstrates automatic cleanup with a small AutoCloseable resource.
 */
public class TryWithResourcesDemo {
    public static boolean demonstrate() {
        DemoResource resource = new DemoResource();
        try (DemoResource ignored = resource) {
            System.out.println("Using the resource inside try-with-resources.");
        }

        // The resource is closed automatically when the try block exits.
        return resource.isClosed();
    }

    private static class DemoResource implements AutoCloseable {
        private boolean closed;

        @Override
        public void close() {
            closed = true;
            System.out.println("Resource closed automatically.");
        }

        private boolean isClosed() {
            return closed;
        }
    }
}
