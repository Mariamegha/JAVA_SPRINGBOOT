import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface DemoInfo {
    String value();
}

public class CustomAnnotationDemo {
    public static void run() {
        System.out.println("@DemoInfo is a runtime-retained method annotation.");
        System.out.println("It is applied to annotatedTask(), which ReflectionDemo invokes.");
    }

    @DemoInfo("Runs a method discovered through reflection.")
    public void annotatedTask() {
        System.out.println("Annotated task invoked successfully.");
    }
}
