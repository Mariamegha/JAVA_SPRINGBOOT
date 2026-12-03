import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Demonstrates method references as concise implementations of functional interfaces.
 */
public class MethodReferenceDemo {
    public static boolean demonstrate() {
        // A static method reference: Integer.parseInt(String).
        Function<String, Integer> parseInteger = Integer::parseInt;

        // A bound instance method reference: this String's toUpperCase method.
        String text = "lambda";
        Supplier<String> uppercase = text::toUpperCase;

        // A constructor reference creates a StringBuilder from a String.
        Function<String, StringBuilder> createBuilder = StringBuilder::new;

        int parsed = parseInteger.apply("42");
        String upper = uppercase.get();
        String built = createBuilder.apply("method reference").toString();
        System.out.println("Static method reference: " + parsed);
        System.out.println("Instance method reference: " + upper);
        System.out.println("Constructor reference: " + built);

        return parsed == 42
                && "LAMBDA".equals(upper)
                && "method reference".equals(built);
    }
}
