import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateFormattingDemo {
    public static boolean demonstrate() {
        LocalDate date = LocalDate.of(2026, 12, 5);
        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("dd MMM uuuu", Locale.US);
        String formattedDate = date.format(dateFormatter);
        LocalDate parsedDate = LocalDate.parse(formattedDate, dateFormatter);

        LocalDateTime dateTime = LocalDateTime.of(2026, 12, 5, 14, 30);
        DateTimeFormatter dateTimeFormatter =
                DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm");
        String formattedDateTime = dateTime.format(dateTimeFormatter);
        LocalDateTime parsedDateTime =
                LocalDateTime.parse(formattedDateTime, dateTimeFormatter);

        System.out.println("Formatted date: " + formattedDate);
        System.out.println("Parsed date: " + parsedDate);
        System.out.println("Formatted date/time: " + formattedDateTime);
        System.out.println("Parsed date/time: " + parsedDateTime);

        return "05 Dec 2026".equals(formattedDate)
                && date.equals(parsedDate)
                && "2026-12-05 14:30".equals(formattedDateTime)
                && dateTime.equals(parsedDateTime);
    }
}
