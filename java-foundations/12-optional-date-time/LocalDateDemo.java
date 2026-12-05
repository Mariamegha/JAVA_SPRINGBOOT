import java.time.LocalDate;
import java.time.LocalTime;

public class LocalDateDemo {
    public static boolean demonstrate() {
        LocalDate date = LocalDate.of(2026, 12, 5);
        LocalDate laterDate = date.plusDays(7);
        LocalTime time = LocalTime.of(9, 30);
        LocalTime laterTime = time.plusMinutes(45);

        System.out.println("LocalDate: " + date);
        System.out.println("LocalDate plus 7 days: " + laterDate);
        System.out.println("LocalTime: " + time);
        System.out.println("LocalTime plus 45 minutes: " + laterTime);
        System.out.println("Original values remain: " + date + ", " + time);

        return LocalDate.of(2026, 12, 12).equals(laterDate)
                && LocalTime.of(10, 15).equals(laterTime)
                && LocalDate.of(2026, 12, 5).equals(date)
                && LocalTime.of(9, 30).equals(time);
    }
}
