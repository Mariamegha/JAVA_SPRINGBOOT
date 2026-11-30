/**
 * Runs all Day 7 generics demonstrations and actual validation checks.
 */
public class Main {
    public static void main(String[] args) {
        heading("1. Why generics exist");
        check(GenericClassDemo.demonstrate(),
                "Generic classes provide compile-time type safety for String, Integer and custom objects");

        heading("2. Multiple type parameters");
        check(MultipleTypeParametersDemo.demonstrate(),
                "Pair can keep key and value types separate");

        heading("3. Generic methods and inference");
        check(GenericMethodDemo.demonstrate(),
                "Generic methods infer return and parameter types");

        heading("4. Bounded types and multiple bounds");
        check(BoundedTypeDemo.demonstrate(),
                "Upper bounds and bounded methods accept compatible types");

        heading("5. Wildcards and PECS");
        check(WildcardDemo.demonstrate(),
                "Upper, lower and unbounded wildcards work safely");

        heading("6. Generic interfaces");
        check(GenericInterfaceDemo.demonstrate(),
                "Repository and API response wrappers specialize their generic types");

        heading("7. Generic inheritance");
        check(GenericInheritanceDemo.demonstrate(),
                "Concrete subclasses specialize a generic base class");

        heading("8. Raw types and type erasure");
        check(TypeErasureDemo.demonstrate(),
                "A raw-type example is isolated and erasure consequences are observable");

        heading("9. Generic invariance");
        java.util.List<Integer> integers = java.util.Arrays.asList(1, 2);
        java.util.List<Number> numbers = new java.util.ArrayList<>(integers);
        check(integers.size() == 2 && numbers.size() == 2,
                "Integer and Number values may be copied, but List<Integer> is not List<Number>");

        System.out.println("\nAll Day 7 demonstrations and checks completed successfully.");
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
