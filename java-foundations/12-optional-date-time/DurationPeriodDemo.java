import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;

public class DurationPeriodDemo {
    public static boolean demonstrate() {
        Instant start = Instant.parse("2026-12-05T09:00:00Z");
        Instant end = Instant.parse("2026-12-05T11:30:00Z");
        Duration elapsed = Duration.between(start, end);

        LocalDate firstDay = LocalDate.of(2026, 3, 1);
        LocalDate lastDay = LocalDate.of(2026, 4, 15);
        Period calendarDifference = Period.between(firstDay, lastDay);

        System.out.println("Duration: " + elapsed);
        System.out.println("Duration in minutes: " + elapsed.toMinutes());
        System.out.println("Period: " + calendarDifference);
        System.out.println("Period components: " + calendarDifference.getMonths()
                + " month(s), " + calendarDifference.getDays() + " day(s)");

        return Duration.ofMinutes(150).equals(elapsed)
                && Period.of(0, 1, 14).equals(calendarDifference);
    }
}
