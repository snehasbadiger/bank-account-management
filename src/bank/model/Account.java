package bank.model;

public class Account extends BankAccount implements Transaction {
    private double balance;
    private static int accountCount = 0;
    private static final String BANK_NAME = "ABC Bank";

    public Account(int accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName);
        this.balance = balance;
        accountCount++;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public double calculateInterest() {
        return balance * 0.03;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
        }
    }

    public final String getBankName() {
        return BANK_NAME;
    }

    public static int getAccountCount() {
        return accountCount;
    }

    @Override
    public String toString() {
        return getAccountNumber() + " | " + getAccountHolderName() + " | Balance: " + balance;
    }
}
