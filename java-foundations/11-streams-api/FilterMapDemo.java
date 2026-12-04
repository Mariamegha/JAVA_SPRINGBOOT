import java.util.Arrays;
import java.util.List;

/**
 * Demonstrates filtering and transforming stream elements.
 */
public class FilterMapDemo {
    public static boolean demonstrate() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> evenSquares = numbers.stream()
                .filter(number -> number % 2 == 0)
                .map(number -> number * number)
                .toList();

        List<Integer> page = numbers.stream()
                .skip(2)
                .limit(3)
                .toList();

        System.out.println("Even numbers mapped to squares: " + evenSquares);
        System.out.println("After skip(2) and limit(3): " + page);

        return evenSquares.equals(Arrays.asList(4, 16, 36))
                && page.equals(Arrays.asList(3, 4, 5));
    }
}
