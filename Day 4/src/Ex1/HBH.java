import java.math.BigDecimal;

public class HBH implements Runnable {
    private final BankAccount account;

    public HBH(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {

        account.withdraw(BigDecimal.valueOf(100));
        System.out.println("Withdrew 100 from account: " + Thread.currentThread().getName());
    }
}
