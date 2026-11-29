import java.io.IOException;

/**
 * Distinguishes explicitly throwing an exception from declaring one with throws.
 */
public class ThrowThrowsDemo {
    public static boolean demonstrate() {
        boolean checkedExceptionCaught = false;
        try {
            // The declaration says this checked exception may reach the caller.
            loadRequiredValue();
        } catch (IOException exception) {
            checkedExceptionCaught = true;
            System.out.println("Caught checked IOException: " + exception.getMessage());
        }

        boolean uncheckedExceptionCaught = false;
        try {
            validateAge(-1);
        } catch (IllegalArgumentException exception) {
            uncheckedExceptionCaught = true;
            System.out.println("Caught unchecked IllegalArgumentException: "
                    + exception.getMessage());
        }

        return checkedExceptionCaught && uncheckedExceptionCaught;
    }

    private static String loadRequiredValue() throws IOException {
        // throw creates and sends this checked exception to the caller.
        throw new IOException("The required value is unavailable.");
    }

    private static void validateAge(int age) {
        if (age < 0) {
            // IllegalArgumentException is unchecked; callers are not forced to catch it.
            throw new IllegalArgumentException("Age cannot be negative.");
        }
    }
}
