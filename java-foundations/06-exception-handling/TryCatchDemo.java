/**
 * Shows how a catch block handles an exception and lets later code continue.
 */
public class TryCatchDemo {
    public static int demonstrate() {
        System.out.println("Before the risky operation.");
        int result = 0;

        try {
            // This text cannot be parsed as an integer, so parseInt throws.
            result = Integer.parseInt("not-a-number");
            System.out.println("This line is skipped when parsing fails.");
        } catch (NumberFormatException exception) {
            System.out.println("Handled invalid number: " + exception.getMessage());
            result = 42;
        }

        // A handled exception does not stop execution after the catch block.
        System.out.println("After the catch block; execution continues.");
        return result;
    }
}
