import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

/**
 * Demonstrates stream sources, pipeline stages and lazy evaluation.
 */
public class StreamBasicsDemo {
    public static boolean demonstrate() {
        List<String> names = Arrays.asList("Ava", "Mia", "Noah", "Oliver");
        String[] arraySource = {"red", "green", "blue"};
        AtomicInteger filteredCount = new AtomicInteger();

        // A stream pipeline has a source, zero or more intermediate operations,
        // and a terminal operation. Intermediate operations run only on demand.
        Stream<String> pipeline = names.stream()
                .filter(name -> {
                    filteredCount.incrementAndGet();
                    return name.length() > 3;
                })
                .map(String::toUpperCase);

        System.out.println("Collection source: " + names);
        System.out.println("Array source via Arrays.stream(): "
                + Arrays.stream(arraySource).toList());
        System.out.println("Stream.of() source: " + Stream.of("one", "two").toList());
        System.out.println("Filter invocations before terminal operation: "
                + filteredCount.get());

        List<String> result = pipeline.toList();
        System.out.println("Pipeline result after toList(): " + result);
        System.out.println("Filter invocations after terminal operation: "
                + filteredCount.get());

        return filteredCount.get() == names.size()
                && result.equals(Arrays.asList("NOAH", "OLIVER"));
    }
}
