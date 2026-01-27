package org.example;

import java.util.Scanner;

import org.example.*;
import org.example.CustomerDAO;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank("My Bank");

        CustomerDAO customerDAO = new CustomerDAO();
        AccountDAO accountDAO = new AccountDAO();

        int choice;

        do {
            System.out.println("\n1. Add customer");
            System.out.println("2. Open account");
            System.out.println("3. Deposit");
            System.out.println("4. Update customer address");
            System.out.println("0. Exit");

            choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Address: ");
                    String address = scanner.nextLine();

                    Customer c = new Customer(id, name, address);

                    bank.addCustomer(c);     // память
                    customerDAO.save(c);     // БД

                    System.out.println("Customer added");
                }

                case 2 -> {
                    System.out.print("Customer ID: ");
                    int id = scanner.nextInt();

                    System.out.print("Initial deposit: ");
                    double dep = scanner.nextDouble();

                    Customer c = bank.findCustomerById(id);
                    if (c != null) {
                        Account acc = bank.openAccount(c, dep);
                        accountDAO.save(acc);   // БД
                        System.out.println("Account opened");
                    } else {
                        System.out.println("Customer not found");
                    }
                }

                case 3 -> {
                    System.out.print("Account number: ");
                    String num = scanner.next();

                    System.out.print("Amount: ");
                    double amt = scanner.nextDouble();

                    Account acc = bank.findAccount(num);
                    if (acc != null) {
                        acc.deposit(amt);                        // память
                        accountDAO.updateBalance(num, acc.getBalance()); // БД
                        System.out.println("Deposit successful");
                    }
                }

                case 4 -> {
                    System.out.print("Customer ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("New address: ");
                    String addr = scanner.nextLine();

                    Customer c = bank.findCustomerById(id);
                    if (c != null) {
                        c.updateAddress(addr);           // память
                        customerDAO.updateAddress(id, addr); // БД
                        System.out.println("Address updated");
                    }
                }
            }

        } while (choice != 0);

        scanner.close();
    }
}
