package Ex1;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        BankAccount bankAccount = new BankAccount("06504967964", BigDecimal.valueOf(1000));

        CMW cmw = new CMW(bankAccount);
        HBH hbh = new HBH(bankAccount);
        BalanceChecker balanceChecker = new BalanceChecker(bankAccount);

        Thread cmwThread = new Thread(cmw, "Ex1.CMW");
        Thread hbhThread = new Thread(hbh, "Ex1.HBH");
        Thread balanceCheckerThread = new Thread(balanceChecker, "Ex1.BalanceChecker");

        cmwThread.start();
        hbhThread.start();
        balanceCheckerThread.start();

        try {
            cmwThread.join();
            hbhThread.join();
            balanceCheckerThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}