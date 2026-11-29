/**
 * Shows an unchecked exception moving up a call chain to the caller.
 */
public class ExceptionPropagationDemo {
    public static String demonstrate() {
        try {
            firstMethod();
            return "No exception";
        } catch (IllegalStateException exception) {
            // Neither intermediate method catches it; the caller handles it here.
            System.out.println("Caller caught: " + exception.getMessage());
            return exception.getMessage();
        }
    }

    private static void firstMethod() {
        try {
            secondMethod();
        } finally {
            System.out.println("firstMethod is unwinding.");
        }
    }

    private static void secondMethod() {
        try {
            deepestMethod();
        } finally {
            System.out.println("secondMethod is unwinding.");
        }
    }

    private static void deepestMethod() {
        // With no matching catch here, the exception propagates to the caller.
        throw new IllegalStateException("Problem from the deepest method");
    }
}
