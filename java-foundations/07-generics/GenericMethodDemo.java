import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates generic methods that are independent of class type parameters.
 */
public class GenericMethodDemo {
    public static <T> T firstOrDefault(List<T> values, T defaultValue) {
        return values.isEmpty() ? defaultValue : values.get(0);
    }

    public static <T> T identity(T value) {
        return value;
    }

    public static <T, R> R convert(T value, java.util.function.Function<T, R> converter) {
        return converter.apply(value);
    }

    public static boolean demonstrate() {
        List<String> names = new ArrayList<>();
        names.add("Maya");

        List<Integer> noNumbers = new ArrayList<>();

        // Java infers T as String and T as Integer from the arguments.
        String firstName = firstOrDefault(names, "Unknown");
        Integer fallback = firstOrDefault(noNumbers, -1);
        String explicitIdentity = GenericMethodDemo.<String>identity("inferred or explicit");
        Integer length = convert("Generics", value -> value.length());

        return "Maya".equals(firstName)
                && fallback == -1
                && "inferred or explicit".equals(explicitIdentity)
                && length == 8;
    }
}
