import bank.model.Account;
import bank.service.AccountManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AccountManager manager = new AccountManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1 Add Account");
            System.out.println("2 Deposit");
            System.out.println("3 Withdraw");
            System.out.println("4 Display Account Details");
            System.out.println("5 Calculate Interest");
            System.out.println("6 Get Account Count");
            System.out.println("7 Get Balance");
            System.out.println("8 Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter account number");
                    int num = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter holder name");
                    String name = sc.nextLine();
                    System.out.println("Enter initial balance");
                    double bal = sc.nextDouble();
                    Account a = new Account(num, name, bal);
                    manager.addAccount(a);
                    break;
                case 2:
                    System.out.println("Enter account number");
                    int dnum = sc.nextInt();
                    Account dacc = manager.findAccount(dnum);
                    if (dacc != null) {
                        System.out.println("Enter deposit amount");
                        double damt = sc.nextDouble();
                        dacc.deposit(damt);
                    }
                    break;
                case 3:
                    System.out.println("Enter account number");
                    int wnum = sc.nextInt();
                    Account wacc = manager.findAccount(wnum);
                    if (wacc != null) {
                        System.out.println("Enter withdraw amount");
                        double wamt = sc.nextDouble();
                        wacc.withdraw(wamt);
                    }
                    break;
                case 4:
                    manager.getAllAccounts().forEach(System.out::println);
                    break;
                case 5:
                    System.out.println("Enter account number");
                    int inum = sc.nextInt();
                    Account iacc = manager.findAccount(inum);
                    if (iacc != null) {
                        System.out.println("Interest: " + iacc.calculateInterest());
                    }
                    break;
                case 6:
                    System.out.println("Total Accounts: " + Account.getAccountCount());
                    break;
                case 7:
                    System.out.println("Enter account number");
                    int bnum = sc.nextInt();
                    Account bacc = manager.findAccount(bnum);
                    if (bacc != null) {
                        System.out.println("Balance: " + bacc.getBalance());
                    }
                    break;
                case 8:
                    System.exit(0);
                    break;
            }
        }
    }
}
