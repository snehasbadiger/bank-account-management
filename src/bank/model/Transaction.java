package bank.model;

public interface Transaction {
    void deposit(double amount);
    void withdraw(double amount);
}
