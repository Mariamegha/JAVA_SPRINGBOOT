import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class OptionalBasicsDemo {
    public static boolean demonstrate() {
        Optional<String> present = Optional.of("Ada");
        Optional<String> nullable = Optional.ofNullable(null);
        Optional<String> empty = Optional.empty();

        AtomicInteger fallbackEvaluations = new AtomicInteger();
        String presentOrElse = present.orElse(fallbackValue(fallbackEvaluations));
        String presentOrElseGet =
                present.orElseGet(() -> fallbackValue(fallbackEvaluations));
        String missingOrElse = empty.orElse(fallbackValue(fallbackEvaluations));
        String missingOrElseGet =
                nullable.orElseGet(() -> fallbackValue(fallbackEvaluations));

        StringBuilder visited = new StringBuilder();
        present.ifPresent(visited::append);
        String thrownForEmpty = "";
        try {
            empty.orElseThrow();
        } catch (NoSuchElementException exception) {
            thrownForEmpty = exception.getClass().getSimpleName();
        }

        System.out.println("Optional.of: " + present);
        System.out.println("Optional.ofNullable(null): " + nullable);
        System.out.println("Optional.empty: " + empty);
        System.out.println("present.isPresent(): " + present.isPresent());
        System.out.println("empty.isPresent(): " + empty.isPresent());
        System.out.println("ifPresent value: " + visited);
        System.out.println("present.orElse(...): " + presentOrElse);
        System.out.println("present.orElseGet(...): " + presentOrElseGet);
        System.out.println("empty.orElse(...): " + missingOrElse);
        System.out.println("nullable.orElseGet(...): " + missingOrElseGet);
        System.out.println("orElseThrow() on empty: " + thrownForEmpty);
        System.out.println("Fallback evaluations: " + fallbackEvaluations.get());

        return "Ada".equals(presentOrElse)
                && "Ada".equals(presentOrElseGet)
                && "fallback".equals(missingOrElse)
                && "fallback".equals(missingOrElseGet)
                && present.isPresent()
                && !nullable.isPresent()
                && empty.isEmpty()
                && "Ada".contentEquals(visited)
                && "NoSuchElementException".equals(thrownForEmpty)
                && fallbackEvaluations.get() == 3;
    }

    private static String fallbackValue(AtomicInteger evaluations) {
        evaluations.incrementAndGet();
        return "fallback";
    }
}
