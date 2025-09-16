package bank.service;

import bank.model.Account;
import java.util.ArrayList;
import java.util.List;

public class AccountManager {
    private List<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account findAccount(int accountNumber) {
        return accounts.stream().filter(a -> a.getAccountNumber() == accountNumber).findFirst().orElse(null);
    }

    public List<Account> getAllAccounts() {
        return accounts;
    }
}
