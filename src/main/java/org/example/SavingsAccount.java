package org.example;

public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, Customer owner, double balance) {
        super(accountNumber, owner, balance);
    }
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }

    }
}
