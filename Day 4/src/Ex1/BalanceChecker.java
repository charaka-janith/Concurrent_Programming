import java.math.BigDecimal;

public class BalanceChecker implements Runnable {
    private final BankAccount account;

    public BalanceChecker(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        // This method is used to check the balance of the account
        BigDecimal balance = account.getBalance();
        System.out.println("Current balance: " + balance);
    }
}
