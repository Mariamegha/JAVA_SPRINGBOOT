import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates unbounded and bounded wildcards using the PECS rule.
 */
public class WildcardDemo {
    public static double sum(List<? extends Number> numbers) {
        // Upper-bounded wildcard: we may safely read Numbers from this list.
        double total = 0;
        for (Number number : numbers) {
            total += number.doubleValue();
        }
        return total;
    }

    public static void copyNumbers(List<? super Integer> destination) {
        // Lower-bounded wildcard: Integer values can safely be added.
        destination.add(10);
        destination.add(20);
    }

    public static int countValues(List<?> values) {
        // Unbounded wildcard: unknown element type, but the collection's size is usable.
        return values.size();
    }

    public static boolean demonstrate() {
        List<Integer> integers = new ArrayList<>();
        integers.add(1);
        integers.add(2);

        List<Number> numbers = new ArrayList<>();
        copyNumbers(numbers);

        List<Object> objects = new ArrayList<>();
        copyNumbers(objects);

        // Producers use ? extends; consumers use ? super.
        double sum = sum(integers);

        // Generic types are invariant: these assignments are intentionally not used.
        // List<Integer> integerList = numbers; // does not compile
        // List<Number> numberList = integers; // does not compile

        return sum == 3.0
                && countValues(integers) == 2
                && numbers.contains(10)
                && objects.contains(20);
    }
}
