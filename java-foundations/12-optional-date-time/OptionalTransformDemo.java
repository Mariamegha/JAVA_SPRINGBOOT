import java.util.Optional;

public class OptionalTransformDemo {
    public static boolean demonstrate() {
        Optional<String> source = Optional.of("java");
        Optional<String> mapped = source.map(String::toUpperCase);
        Optional<Integer> parsed = Optional.of("42")
                .flatMap(OptionalTransformDemo::parsePositiveInteger);
        Optional<Integer> invalid = Optional.of("-1")
                .flatMap(OptionalTransformDemo::parsePositiveInteger);
        Optional<String> mappedEmpty = Optional.<String>empty()
                .map(String::toUpperCase);

        System.out.println("map(String::toUpperCase): " + mapped);
        System.out.println("flatMap(parse positive integer): " + parsed);
        System.out.println("flatMap rejects negative value: " + invalid);
        System.out.println("map on empty: " + mappedEmpty);

        return mapped.equals(Optional.of("JAVA"))
                && parsed.equals(Optional.of(42))
                && invalid.isEmpty()
                && mappedEmpty.isEmpty();
    }

    private static Optional<Integer> parsePositiveInteger(String value) {
        int parsed = Integer.parseInt(value);
        return parsed > 0 ? Optional.of(parsed) : Optional.empty();
    }
}
