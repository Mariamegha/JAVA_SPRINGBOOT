import java.util.ArrayList;
import java.util.List;

/**
 * Shows finally on ordinary completion, after a handled exception, and before return.
 */
public class FinallyDemo {
    public static boolean demonstrate() {
        List<String> normalFlow = new ArrayList<>();
        try {
            normalFlow.add("try");
            System.out.println("Normal try block completed.");
        } finally {
            normalFlow.add("finally");
            System.out.println("finally ran after normal completion.");
        }

        List<String> handledFlow = new ArrayList<>();
        try {
            // This explicit throw transfers control to the matching catch block.
            throw new IllegalStateException("expected demonstration exception");
        } catch (IllegalStateException exception) {
            handledFlow.add("catch");
            System.out.println("Handled exception: " + exception.getMessage());
        } finally {
            handledFlow.add("finally");
            System.out.println("finally ran after the exception was handled.");
        }

        List<String> returnFlow = new ArrayList<>();
        String returnValue = returnFromTry(returnFlow);
        System.out.println("Method returned: " + returnValue);

        return normalFlow.toString().equals("[try, finally]")
                && handledFlow.toString().equals("[catch, finally]")
                && returnFlow.toString().equals("[try, finally]")
                && "returned from try".equals(returnValue);
    }

    private static String returnFromTry(List<String> events) {
        try {
            events.add("try");
            return "returned from try";
        } finally {
            // finally runs before the pending return completes.
            events.add("finally");
            System.out.println("finally ran before the method returned.");
        }
    }
}
