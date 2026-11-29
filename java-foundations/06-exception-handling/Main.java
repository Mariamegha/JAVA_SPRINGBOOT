/**
 * Runs the Day 6 exception-handling demonstrations and verifies their results.
 */
public class Main {
    public static void main(String[] args) {
        heading("1. Basic try/catch and continuation");
        int recoveredValue = TryCatchDemo.demonstrate();
        check(recoveredValue == 42, "Execution continues after a handled exception");

        heading("2. Multiple catch blocks and multi-catch");
        check(MultipleCatchDemo.demonstrate(),
                "Specific catches, ordering and multi-catch behave as expected");

        heading("3. finally execution");
        check(FinallyDemo.demonstrate(),
                "finally runs on normal, handled-exception and return paths");

        heading("4. throw and throws");
        check(ThrowThrowsDemo.demonstrate(),
                "Checked and unchecked exceptions are thrown and handled");

        heading("5. Exception propagation");
        String propagatedMessage = ExceptionPropagationDemo.demonstrate();
        check("Problem from the deepest method".equals(propagatedMessage),
                "The caller catches the exception after stack unwinding");

        heading("6. Custom business exception");
        check(CustomExceptionDemo.demonstrate(),
                "A failed withdrawal leaves the account balance unchanged");

        heading("7. Try-with-resources");
        check(TryWithResourcesDemo.demonstrate(),
                "The AutoCloseable resource closes automatically");

        heading("8. Exception information");
        check(ExceptionInfoDemo.demonstrate(),
                "The message, exception text and a stack frame are available");

        heading("9. Bank account state checks");
        BankAccount account = new BankAccount("Maya", new java.math.BigDecimal("100.00"));
        account.deposit(new java.math.BigDecimal("25.50"));
        check(account.getBalance().compareTo(new java.math.BigDecimal("125.50")) == 0,
                "A valid deposit updates the balance");

        account.withdraw(new java.math.BigDecimal("25.50"));
        check(account.getBalance().compareTo(new java.math.BigDecimal("100.00")) == 0,
                "A valid withdrawal updates the balance");

        try {
            account.withdraw(new java.math.BigDecimal("150.00"));
            throw new AssertionError("Expected an insufficient-balance exception");
        } catch (InsufficientBalanceException exception) {
            check(account.getBalance().compareTo(new java.math.BigDecimal("100.00")) == 0,
                    "A rejected withdrawal cannot make the balance negative");
        }

        try {
            account.deposit(new java.math.BigDecimal("-1.00"));
            throw new AssertionError("Expected an invalid-amount exception");
        } catch (IllegalArgumentException exception) {
            check(account.getBalance().compareTo(new java.math.BigDecimal("100.00")) == 0,
                    "An invalid deposit cannot change the balance");
        }

        System.out.println("\nAll Day 6 demonstrations and checks completed successfully.");
    }

    private static void heading(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError("Check failed: " + description);
        }
        System.out.println("PASS: " + description);
    }
}
