import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Demonstrates common stream terminal operations.
 */
public class TerminalOperationsDemo {
    public static boolean demonstrate() {
        List<Integer> numbers = Arrays.asList(3, 7, 2, 9);
        List<Integer> visited = new ArrayList<>();
        numbers.stream().forEach(visited::add);

        long count = numbers.stream().count();
        Optional<Integer> minimum = numbers.stream().min(Integer::compareTo);
        Optional<Integer> maximum = numbers.stream().max(Integer::compareTo);
        Optional<Integer> first = numbers.stream().findFirst();
        boolean hasEven = numbers.stream().anyMatch(number -> number % 2 == 0);
        boolean allPositive = numbers.stream().allMatch(number -> number > 0);
        boolean noneNegative = numbers.stream().noneMatch(number -> number < 0);

        System.out.println("forEach visited: " + visited);
        System.out.println("count: " + count);
        System.out.println("min: " + minimum.orElseThrow());
        System.out.println("max: " + maximum.orElseThrow());
        System.out.println("findFirst: " + first.orElseThrow());
        System.out.println("anyMatch(even): " + hasEven);
        System.out.println("allMatch(positive): " + allPositive);
        System.out.println("noneMatch(negative): " + noneNegative);

        return visited.equals(numbers)
                && count == 4
                && minimum.orElseThrow() == 2
                && maximum.orElseThrow() == 9
                && first.orElseThrow() == 3
                && hasEven
                && allPositive
                && noneNegative;
    }
}
