//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        BankAcct acct = new BankAcct("649817434");

        Runnable cmw = new CMW(acct);
        Runnable hbh = new HBH(acct);

        Thread wife = new Thread(cmw, "Wife");
        Thread husband = new Thread(hbh, "Husband");
        wife.start();
        husband.start();
    }
}