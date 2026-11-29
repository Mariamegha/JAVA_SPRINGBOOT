/**
 * Shows useful exception details without printing a full stack trace.
 */
public class ExceptionInfoDemo {
    public static boolean demonstrate() {
        try {
            throw new IllegalArgumentException("A short example message.");
        } catch (IllegalArgumentException exception) {
            String firstFrame = exception.getStackTrace().length == 0
                    ? ""
                    : exception.getStackTrace()[0].toString();

            System.out.println("getMessage(): " + exception.getMessage());
            System.out.println("toString(): " + exception);
            System.out.println("First stack frame: " + firstFrame);

            return "A short example message.".equals(exception.getMessage())
                    && exception.toString().contains("IllegalArgumentException")
                    && !firstFrame.isEmpty();
        }
    }
}
