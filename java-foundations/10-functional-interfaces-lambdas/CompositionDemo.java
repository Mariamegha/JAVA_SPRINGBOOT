import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Demonstrates composing predicates and functions.
 */
public class CompositionDemo {
    public static boolean demonstrate() {
        Predicate<String> hasAtLeastFourCharacters = text -> text.length() >= 4;
        Predicate<String> startsWithA = text -> text.startsWith("A");

        Predicate<String> longAndStartsWithA =
                hasAtLeastFourCharacters.and(startsWithA);
        Predicate<String> longOrStartsWithA =
                hasAtLeastFourCharacters.or(startsWithA);
        Predicate<String> notLong =
                hasAtLeastFourCharacters.negate();

        Function<String, String> trim = String::trim;
        Function<String, String> addGreeting = text -> "Hello, " + text;
        Function<String, String> greetingThenTrimmed =
                trim.andThen(addGreeting);
        Function<String, String> trimmedThenGreeting =
                addGreeting.compose(trim);

        boolean andResult = longAndStartsWithA.test("Apple");
        boolean orResult = longOrStartsWithA.test("A");
        boolean negateResult = notLong.test("API");
        String andThenResult = greetingThenTrimmed.apply("  Java  ");
        String composeResult = trimmedThenGreeting.apply("  Java  ");

        System.out.println("Predicate and(): " + andResult);
        System.out.println("Predicate or(): " + orResult);
        System.out.println("Predicate negate(): " + negateResult);
        System.out.println("Function andThen(): " + andThenResult);
        System.out.println("Function compose(): " + composeResult);

        return andResult
                && orResult
                && negateResult
                && "Hello, Java".equals(andThenResult)
                && "Hello, Java".equals(composeResult);
    }
}
