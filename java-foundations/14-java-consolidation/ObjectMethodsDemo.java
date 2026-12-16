import java.util.Objects;

public class ObjectMethodsDemo {
    public static void run() {
        Course first = new Course("JAVA-101", "Java Foundations");
        Course sameCourse = new Course("JAVA-101", "Java Foundations");

        System.out.println("toString(): " + first);
        System.out.println("first == sameCourse: " + (first == sameCourse));
        System.out.println("first.equals(sameCourse): " + first.equals(sameCourse));
        System.out.println("first.hashCode(): " + first.hashCode());
        System.out.println("sameCourse.hashCode(): " + sameCourse.hashCode());
    }

    private static final class Course {
        private final String code;
        private final String title;

        private Course(String code, String title) {
            this.code = code;
            this.title = title;
        }

        @Override
        public String toString() {
            return "Course{code='" + code + "', title='" + title + "'}";
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Course)) {
                return false;
            }
            Course course = (Course) other;
            return code.equals(course.code) && title.equals(course.title);
        }

        @Override
        public int hashCode() {
            return Objects.hash(code, title);
        }
    }
}
