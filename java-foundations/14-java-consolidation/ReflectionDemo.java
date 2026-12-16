import java.lang.reflect.Method;

public class ReflectionDemo {
    public static void run() throws ReflectiveOperationException {
        CustomAnnotationDemo demo = new CustomAnnotationDemo();

        for (Method method : CustomAnnotationDemo.class.getDeclaredMethods()) {
            DemoInfo info = method.getAnnotation(DemoInfo.class);
            if (info != null) {
                System.out.println("Discovered @DemoInfo value: " + info.value());
                method.invoke(demo);
            }
        }
    }
}
