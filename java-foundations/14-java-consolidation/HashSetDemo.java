import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
    public static void run() {
        Set<EqualsHashCodeDemo.Student> students = new HashSet<>();

        boolean firstAdded = students.add(new EqualsHashCodeDemo.Student(42, "Maya"));
        boolean duplicateAdded = students.add(new EqualsHashCodeDemo.Student(42, "Maya"));

        System.out.println("First student added: " + firstAdded);
        System.out.println("Equal student added again: " + duplicateAdded);
        System.out.println("Set size: " + students.size());
        System.out.println("Set contents: " + students);
    }
}
