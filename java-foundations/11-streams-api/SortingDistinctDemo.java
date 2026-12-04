import java.util.Arrays;
import java.util.List;

/**
 * Demonstrates sorting, removing duplicates and selecting a slice.
 */
public class SortingDistinctDemo {
    public static boolean demonstrate() {
        List<Integer> values = Arrays.asList(5, 2, 3, 2, 1, 5, 4);

        List<Integer> sortedDistinct = values.stream()
                .distinct()
                .sorted()
                .toList();
        List<Integer> middleValues = sortedDistinct.stream()
                .skip(1)
                .limit(3)
                .toList();

        System.out.println("Sorted distinct values: " + sortedDistinct);
        System.out.println("After skip(1) and limit(3): " + middleValues);

        return sortedDistinct.equals(Arrays.asList(1, 2, 3, 4, 5))
                && middleValues.equals(Arrays.asList(2, 3, 4));
    }
}
