package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class Bank {
    private String name;
    private List<Account> accounts = new ArrayList<>();
    private int nextAccountNumber = 1;

    public Bank(String name) {
        this.name = name;
    }

    public Account openAccount(Customer customer, double initialDeposit) {
        String num = String.valueOf(nextAccountNumber++);
        Account acc = new SavingsAccount(num, customer, initialDeposit);
        accounts.add(acc);
        return acc;
    }

    public Account findAccount(String number) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(number)) {
                return acc;
            }
        }
        return null;
    }

    public List<Account> filterByBalance(double min) {
        List<Account> result = new ArrayList<>();
        for (Account acc : accounts) {
            if (acc.getBalance() >= min) result.add(acc);
        }
        return result;
    }

    public void sortByBalance() {
        accounts.sort(Comparator.comparingDouble(Account::getBalance));
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}
