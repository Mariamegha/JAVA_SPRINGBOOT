import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Demonstrates grouping, downstream collectors and partitioning.
 */
public class GroupingDemo {
    public static boolean demonstrate() {
        List<String> names = Arrays.asList("Ava", "Mia", "Noah", "Liam", "Emma");

        Map<Integer, Long> countsByLength = names.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        String joinedNames = names.stream()
                .collect(Collectors.joining(", ", "[", "]"));
        Map<Boolean, List<String>> partitioned = names.stream()
                .collect(Collectors.partitioningBy(name -> name.length() >= 4));

        System.out.println("Counts grouped by name length: " + countsByLength);
        System.out.println("Joined names: " + joinedNames);
        System.out.println("Partitioned by length >= 4: " + partitioned);

        return countsByLength.get(3) == 2L
                && countsByLength.get(4) == 3L
                && "[Ava, Mia, Noah, Liam, Emma]".equals(joinedNames)
                && partitioned.get(true).equals(Arrays.asList("Noah", "Liam", "Emma"))
                && partitioned.get(false).equals(Arrays.asList("Ava", "Mia"));
    }
}
