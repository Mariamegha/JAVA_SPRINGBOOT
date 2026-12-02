/**
 * Runs the Day 9 enum and record demonstrations with runtime checks.
 */
public class Main {
    public static void main(String[] args) {
        heading("1. Enum basics and type safety");
        check(EnumBasicsDemo.demonstrate(),
                "Enum values, names, ordinals, valueOf, safer types, and switch work");

        heading("2. Enums with fields and methods");
        check(EnumWithFieldsDemo.demonstrate(),
                "Enum constants hold constructor-initialized data and behavior");

        heading("3. Record basics");
        check(RecordBasicsDemo.demonstrate(),
                "Records provide accessors, value equality, hash codes, and useful toString output");

        heading("4. Record validation");
        check(RecordValidationDemo.demonstrate(),
                "Compact constructors normalize valid input and reject invalid values");

        System.out.println("\nAll Day 9 demonstrations and checks completed successfully.");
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
