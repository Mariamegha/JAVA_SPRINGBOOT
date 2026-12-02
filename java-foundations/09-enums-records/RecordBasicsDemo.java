import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates generated record methods and shallow immutability.
 */
public class RecordBasicsDemo {
    // The compiler supplies a canonical constructor, accessors, equals(),
    // hashCode(), and toString() for this record.
    public record Student(String name, int year) {
    }

    // A record's component reference is final, but a referenced object may
    // still be mutable. Records are therefore only shallowly immutable.
    public record Course(String title, List<String> topics) {
    }

    public static boolean demonstrate() {
        Student first = new Student("Ari", 2);
        Student sameValue = new Student("Ari", 2);
        Student differentValue = new Student("Ari", 3);

        System.out.println("Generated accessor name(): " + first.name());
        System.out.println("Generated toString(): " + first);
        System.out.println("Generated hashCode(): " + first.hashCode());

        List<String> topics = new ArrayList<>();
        topics.add("Enums");
        Course course = new Course("Java Foundations", topics);
        course.topics().add("Records");
        System.out.println("Mutable component changed through accessor: " + course.topics());

        return "Ari".equals(first.name())
                && first.year() == 2
                && first.equals(sameValue)
                && first.hashCode() == sameValue.hashCode()
                && !first.equals(differentValue)
                && first.toString().contains("name=Ari")
                && course.topics().size() == 2
                && "Records".equals(course.topics().get(1));
    }
}
