/**
 * Runs the Day 10 functional interface and lambda demonstrations.
 */
public class Main {
    public static void main(String[] args) {
        heading("1. Custom functional interface and implementation styles");
        check(FunctionalInterfaceDemo.demonstrate(),
                "A custom functional interface works with an anonymous class and a lambda");

        heading("2. Lambda syntax");
        check(LambdaSyntaxDemo.demonstrate(),
                "Zero, one and multiple parameters and expression/block bodies work");

        heading("3. Built-in functional interfaces");
        check(BuiltInInterfacesDemo.demonstrate(),
                "Predicate, Consumer, Function, Supplier and operator interfaces work");

        heading("4. Method references");
        check(MethodReferenceDemo.demonstrate(),
                "Static, instance and constructor references work");

        heading("5. Variable capture");
        check(VariableCaptureDemo.demonstrate(),
                "A lambda captures an effectively final local variable");

        heading("6. Composition");
        check(CompositionDemo.demonstrate(),
                "Predicate and Function composition produce the expected results");

        System.out.println("\nAll Day 10 demonstrations and checks completed successfully.");
    }

    private static void heading(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError("Check failed: " + description);
        }
        System.out.println("PASS: " + description);
    }
}
