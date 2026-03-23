/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Banking_System;

/**
 *
 * @author Nadeesh Malaka
 */
public class BankAccount {
    private static BankAccount instance;
    private String owner;
    private double balance;

    private BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;
    }

    public static BankAccount getInstance(String owner, double initialBalance) {
        if (instance == null) {
            instance = new BankAccount(owner, initialBalance);
        }
        return instance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("  Deposited $" + amount + " | New Balance: $" + balance);
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("  Withdrew $" + amount + " | New Balance: $" + balance);
            return true;
        } else {
            System.out.println("  Insufficient balance!");
            return false;
        }
    }

    public void checkBalance() {
        System.out.println("  Account: " + owner + " | Current Balance: $" + balance);
    }
}
