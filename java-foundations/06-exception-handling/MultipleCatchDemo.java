/**
 * Shows specific catch blocks, subclass-before-superclass ordering and multi-catch.
 */
public class MultipleCatchDemo {
    public static boolean demonstrate() {
        boolean caughtSpecificNumberException = false;
        try {
            // NumberFormatException is a subclass of IllegalArgumentException.
            Integer.parseInt("twelve");
        } catch (NumberFormatException exception) {
            caughtSpecificNumberException = true;
            System.out.println("Specific catch: " + exception.getClass().getSimpleName());
        } catch (IllegalArgumentException exception) {
            System.out.println("General invalid-argument catch: " + exception.getMessage());
        }

        boolean caughtSpecificIndexException = false;
        try {
            // Index 2 is outside this one-element array.
            int[] numbers = {10};
            System.out.println(numbers[2]);
        } catch (ArrayIndexOutOfBoundsException exception) {
            caughtSpecificIndexException = true;
            System.out.println("Specific catch: " + exception.getClass().getSimpleName());
        } catch (IndexOutOfBoundsException exception) {
            System.out.println("General index catch: " + exception.getMessage());
        }

        boolean caughtWithMultiCatch = false;
        try {
            parseTrimmedNumber(null);
        } catch (NumberFormatException | NullPointerException exception) {
            caughtWithMultiCatch = true;
            System.out.println("Multi-catch handled: "
                    + exception.getClass().getSimpleName());
        }

        return caughtSpecificNumberException
                && caughtSpecificIndexException
                && caughtWithMultiCatch;
    }

    private static int parseTrimmedNumber(String text) {
        // Calling trim on null throws NullPointerException; invalid text can instead
        // throw NumberFormatException. Both are handled by the same multi-catch.
        return Integer.parseInt(text.trim());
    }
}
