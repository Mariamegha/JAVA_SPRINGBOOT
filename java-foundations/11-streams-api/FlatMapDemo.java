import java.util.Arrays;
import java.util.List;

/**
 * Demonstrates flattening nested collections with flatMap().
 */
public class FlatMapDemo {
    public static boolean demonstrate() {
        List<List<String>> teams = Arrays.asList(
                Arrays.asList("Ava", "Mia"),
                Arrays.asList("Noah"),
                Arrays.asList("Liam", "Emma"));

        List<String> allMembers = teams.stream()
                .flatMap(List::stream)
                .toList();

        System.out.println("Nested teams: " + teams);
        System.out.println("Flattened members: " + allMembers);

        return allMembers.equals(Arrays.asList("Ava", "Mia", "Noah", "Liam", "Emma"));
    }
}
