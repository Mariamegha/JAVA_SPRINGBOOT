import java.util.Objects;

public class EqualsHashCodeDemo {
    public static void run() {
        Student first = new Student(42, "Maya");
        Student second = new Student(42, "Maya");

        System.out.println("first == second: " + (first == second));
        System.out.println("first.equals(second): " + first.equals(second));
        System.out.println("first.hashCode(): " + first.hashCode());
        System.out.println("second.hashCode(): " + second.hashCode());
    }

    // Student ID defines equality, so both equals and hashCode use that same field.
    public static final class Student {
        private final int id;
        private final String name;

        public Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Student)) {
                return false;
            }
            Student student = (Student) other;
            return id == student.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }

        @Override
        public String toString() {
            return "Student{id=" + id + ", name='" + name + "'}";
        }
    }
}
