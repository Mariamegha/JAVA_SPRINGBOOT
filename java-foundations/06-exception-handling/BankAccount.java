import java.math.BigDecimal;

/**
 * Keeps a non-negative balance and changes it only through validated transactions.
 */
public class BankAccount {
    private final String accountHolder;
    private BigDecimal balance;

    public BankAccount(String accountHolder, BigDecimal initialBalance) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder must not be blank.");
        }
        if (initialBalance == null || initialBalance.signum() < 0) {
            throw new IllegalArgumentException(
                    "Initial balance must be non-negative.");
        }

        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        validatePositiveAmount(amount);
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        validatePositiveAmount(amount);
        if (amount.compareTo(balance) > 0) {
            throw new InsufficientBalanceException(
                    "Cannot withdraw " + amount + "; available balance is " + balance + ".");
        }

        balance = balance.subtract(amount);
    }

    private void validatePositiveAmount(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive.");
        }
    }
}
