import java.util.List;
import java.util.stream.IntStream;

/**
 * Demonstrates primitive integer streams and their numeric operations.
 */
public class PrimitiveStreamsDemo {
    public static boolean demonstrate() {
        List<Integer> exclusiveEnd = IntStream.range(1, 5).boxed().toList();
        List<Integer> inclusiveEnd = IntStream.rangeClosed(1, 5).boxed().toList();
        int sum = IntStream.rangeClosed(1, 5).sum();

        System.out.println("IntStream.range(1, 5): " + exclusiveEnd);
        System.out.println("IntStream.rangeClosed(1, 5): " + inclusiveEnd);
        System.out.println("Sum from rangeClosed(1, 5): " + sum);

        return exclusiveEnd.equals(List.of(1, 2, 3, 4))
                && inclusiveEnd.equals(List.of(1, 2, 3, 4, 5))
                && sum == 15;
    }
}
