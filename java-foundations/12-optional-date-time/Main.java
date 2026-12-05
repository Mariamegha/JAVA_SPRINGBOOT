/**
 * Runs the Day 12 Optional and Java Date/Time demonstrations.
 */
public class Main {
    public static void main(String[] args) {
        heading("1. Optional creation and fallback methods");
        check(OptionalBasicsDemo.demonstrate(),
                "Optional creation, presence checks, actions and fallbacks work");

        heading("2. Optional transformations");
        check(OptionalTransformDemo.demonstrate(),
                "Optional map() and flatMap() transform values safely");

        heading("3. Backend-style user lookup");
        check(OptionalBackendDemo.demonstrate(),
                "User lookup returns a user or throws a custom not-found exception");

        heading("4. Local date and time");
        check(LocalDateDemo.demonstrate(),
                "LocalDate and LocalTime values and immutability work as expected");

        heading("5. Combined and absolute date/time");
        check(DateTimeDemo.demonstrate(),
                "LocalDateTime, ZonedDateTime and Instant represent expected moments");

        heading("6. Timezones and conversion");
        check(TimezoneDemo.demonstrate(),
                "ZoneId conversion preserves the instant across timezones");

        heading("7. Duration and Period");
        check(DurationPeriodDemo.demonstrate(),
                "Duration measures elapsed time and Period measures calendar time");

        heading("8. Formatting and parsing");
        check(DateFormattingDemo.demonstrate(),
                "DateTimeFormatter formats and parses date/time values");

        System.out.println(
                "\nAll Day 12 demonstrations and checks completed successfully.");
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
