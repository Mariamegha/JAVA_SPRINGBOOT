import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimezoneDemo {
    public static boolean demonstrate() {
        ZoneId tokyo = ZoneId.of("Asia/Tokyo");
        ZoneId newYork = ZoneId.of("America/New_York");
        ZonedDateTime tokyoTime = ZonedDateTime.of(
                2026, 12, 5, 21, 0, 0, 0, tokyo);
        ZonedDateTime newYorkTime = tokyoTime.withZoneSameInstant(newYork);

        System.out.println("Source zone: " + tokyo);
        System.out.println("Target zone: " + newYork);
        System.out.println("Tokyo time: " + tokyoTime);
        System.out.println("Same instant in New York: " + newYorkTime);
        System.out.println("Instant preserved: "
                + tokyoTime.toInstant().equals(newYorkTime.toInstant()));

        return tokyoTime.toInstant().equals(newYorkTime.toInstant())
                && newYork.equals(newYorkTime.getZone())
                && !tokyoTime.toLocalDateTime().equals(newYorkTime.toLocalDateTime());
    }
}
