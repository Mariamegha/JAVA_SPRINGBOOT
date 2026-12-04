/**
 * Runs the Day 11 Java Streams API demonstrations.
 */
public class Main {
    public static void main(String[] args) {
        heading("1. Stream sources and pipeline laziness");
        check(StreamBasicsDemo.demonstrate(),
                "Common stream sources work and intermediate operations are lazy");

        heading("2. Filtering and mapping");
        check(FilterMapDemo.demonstrate(),
                "filter(), map(), skip() and limit() produce the expected values");

        heading("3. Flattening nested streams");
        check(FlatMapDemo.demonstrate(),
                "flatMap() converts nested collections into one stream");

        heading("4. Sorting and distinct values");
        check(SortingDistinctDemo.demonstrate(),
                "sorted(), distinct(), skip() and limit() work together");

        heading("5. Terminal operations");
        check(TerminalOperationsDemo.demonstrate(),
                "Common terminal operations return the expected results");

        heading("6. Reduce and collect");
        check(ReduceCollectDemo.demonstrate(),
                "Reduction and collection operations produce expected results");

        heading("7. Grouping and partitioning");
        check(GroupingDemo.demonstrate(),
                "Grouping, counting, joining and partitioning work");

        heading("8. Primitive streams");
        check(PrimitiveStreamsDemo.demonstrate(),
                "IntStream range operations and numeric sum work");

        heading("9. Parallel streams");
        check(ParallelStreamDemo.demonstrate(),
                "Parallel processing is thread-safe and ordered when requested");

        System.out.println("\nAll Day 11 demonstrations and checks completed successfully.");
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
