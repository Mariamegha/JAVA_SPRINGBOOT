import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Demonstrates safe parallel processing and encounter-order guarantees.
 */
public class ParallelStreamDemo {
    public static boolean demonstrate() {
        List<Integer> values = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        Queue<Integer> unspecifiedOrder = new ConcurrentLinkedQueue<>();
        List<Integer> ordered = new java.util.ArrayList<>();

        // ConcurrentLinkedQueue makes the side effect safe, but forEach does
        // not promise that elements arrive in encounter order.
        values.parallelStream().forEach(unspecifiedOrder::add);
        values.parallelStream().forEachOrdered(ordered::add);

        Set<Integer> expectedValues = new HashSet<>(values);
        System.out.println("parallel forEach (order unspecified): " + unspecifiedOrder);
        System.out.println("parallel forEachOrdered: " + ordered);
        System.out.println("Both contain every input value: "
                + (new HashSet<>(unspecifiedOrder).equals(expectedValues)
                && new HashSet<>(ordered).equals(expectedValues)));

        return new HashSet<>(unspecifiedOrder).equals(expectedValues)
                && ordered.equals(values);
    }
}
