package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Bank {
    private String name;
    private List<Account> accounts = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private int nextAccountNumber = 1;

    public Bank(String name) {
        this.name = name;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public Customer findCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public Account openAccount(Customer customer, double initialDeposit) {
        String num = String.valueOf(nextAccountNumber++);
        Account acc = new SavingsAccount(num, customer, initialDeposit);
        accounts.add(acc);
        return acc;
    }

    public Account findAccount(String number) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(number)) return acc;
        }
        return null;
    }

    public void sortByBalance() {
        accounts.sort(Comparator.comparingDouble(Account::getBalance));
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}
