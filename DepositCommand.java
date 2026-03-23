/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Banking_System;

/**
 *
 * @author Nadeesh Malaka
 */
public class DepositCommand implements Command {

    private BankAccount account;
    private double amount;

    public DepositCommand(BankAccount account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public boolean execute() {
        TransactionLogger.getInstance().log("Executing Deposit of $" + amount);
        account.deposit(amount);
        return true;
    }

    @Override
    public void undo() {
        TransactionLogger.getInstance().log("Undoing Deposit of $" + amount);
        account.withdraw(amount);
    }
}














