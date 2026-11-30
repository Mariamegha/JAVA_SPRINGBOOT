import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates upper-bounded type parameters and a multiple-bound type.
 */
public class BoundedTypeDemo {
    public static class NumberBox<T extends Number & Comparable<T>> {
        private final T value;

        public NumberBox(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }

        public boolean isGreaterThan(T other) {
            return value.compareTo(other) > 0;
        }
    }

    public interface Named {
        String getName();
    }

    public static class NameNumber extends Number implements Named, Comparable<NameNumber> {
        private final int value;

        public NameNumber(int value) {
            this.value = value;
        }

        @Override
        public int intValue() {
            return value;
        }

        @Override
        public long longValue() {
            return value;
        }

        @Override
        public float floatValue() {
            return value;
        }

        @Override
        public double doubleValue() {
            return value;
        }

        @Override
        public String getName() {
            return "Number-" + value;
        }

        @Override
        public String toString() {
            return Integer.toString(value);
        }

        @Override
        public int compareTo(NameNumber other) {
            return Integer.compare(value, other.value);
        }
    }

    public static class MultipleBoundBox<T extends Number & Named & Comparable<T>> {
        private final T value;

        public MultipleBoundBox(T value) {
            this.value = value;
        }

        public String describe() {
            return value.getName() + ":" + value;
        }
    }

    public static <T extends Number> double sum(List<? extends T> numbers) {
        double total = 0;
        for (T number : numbers) {
            total += number.doubleValue();
        }
        return total;
    }

    public static boolean demonstrate() {
        NumberBox<Integer> integerBox = new NumberBox<>(10);

        List<Integer> integers = new ArrayList<>();
        integers.add(2);
        integers.add(3);

        List<Double> doubles = new ArrayList<>();
        doubles.add(1.5);
        doubles.add(2.5);

        MultipleBoundBox<NameNumber> nameNumberBox =
                new MultipleBoundBox<>(new NameNumber(15));

        return integerBox.isGreaterThan(5)
                && sum(integers) == 5.0
                && sum(doubles) == 4.0
                && "Number-15:15".equals(nameNumberBox.describe());
    }
}
