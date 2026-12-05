import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class DateTimeDemo {
    public static boolean demonstrate() {
        LocalDateTime localDateTime = LocalDateTime.of(2026, 12, 5, 14, 30);
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneOffset.UTC);
        Instant instant = Instant.parse("2026-12-05T14:30:00Z");
        Instant fromZonedDateTime = zonedDateTime.toInstant();

        System.out.println("LocalDateTime: " + localDateTime);
        System.out.println("ZonedDateTime: " + zonedDateTime);
        System.out.println("Instant: " + instant);

        return instant.equals(fromZonedDateTime)
                && localDateTime.equals(zonedDateTime.toLocalDateTime());
    }
}
