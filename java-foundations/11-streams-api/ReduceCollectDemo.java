import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Demonstrates reduction and common collection strategies.
 */
public class ReduceCollectDemo {
    public static boolean demonstrate() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        Optional<Integer> reducedSum = numbers.stream().reduce(Integer::sum);
        int numericSum = numbers.stream().mapToInt(Integer::intValue).sum();
        int product = numbers.stream().reduce(1, (left, right) -> left * right);

        List<Integer> unmodifiableList = numbers.stream().toList();
        List<Integer> collectedList = numbers.stream().collect(Collectors.toList());
        Set<Integer> collectedSet = numbers.stream()
                .collect(Collectors.toSet());
        List<Integer> mutableList = numbers.stream()
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        mutableList.add(6);

        System.out.println("reduce() sum: " + reducedSum.orElseThrow());
        System.out.println("Numeric sum(): " + numericSum);
        System.out.println("reduce() product: " + product);
        System.out.println("Stream.toList(): " + unmodifiableList);
        System.out.println("Collectors.toList(): " + collectedList);
        System.out.println("Collectors.toSet(): " + collectedSet);
        System.out.println("Mutable collection after add(6): " + mutableList);

        return reducedSum.orElseThrow() == 15
                && numericSum == 15
                && product == 120
                && unmodifiableList.equals(numbers)
                && collectedList.equals(numbers)
                && collectedSet.equals(new HashSet<>(numbers))
                && mutableList.equals(Arrays.asList(1, 2, 3, 4, 5, 6));
    }
}
