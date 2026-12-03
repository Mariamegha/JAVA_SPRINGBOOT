import java.util.function.Function;

/**
 * Demonstrates capture of a local variable by a lambda.
 */
public class VariableCaptureDemo {
    public static boolean demonstrate() {
        // The variable is not reassigned, so it is effectively final and may be captured.
        String label = "item-";
        Function<Integer, String> addLabel = number -> label + number;

        String result = addLabel.apply(7);
        System.out.println("Captured value: " + result);
        return "item-7".equals(result);
    }
}
