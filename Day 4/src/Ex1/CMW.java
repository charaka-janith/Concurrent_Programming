import java.math.BigDecimal;

public class CMW implements Runnable {
    private final BankAccount account;

    public CMW(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        account.deposit(BigDecimal.valueOf(200));
        System.out.println("Deposited 200 to account: " + Thread.currentThread().getName());
    }
}
