import java.math.BigDecimal;

/**
 * Demonstrates a domain-specific unchecked exception from a bank withdrawal.
 */
public class CustomExceptionDemo {
    public static boolean demonstrate() {
        BankAccount account = new BankAccount("Ravi", new BigDecimal("50.00"));

        try {
            // The requested withdrawal is greater than the available balance.
            account.withdraw(new BigDecimal("75.00"));
        } catch (InsufficientBalanceException exception) {
            System.out.println("Business rule handled: " + exception.getMessage());
        }

        return account.getBalance().compareTo(new BigDecimal("50.00")) == 0;
    }
}
