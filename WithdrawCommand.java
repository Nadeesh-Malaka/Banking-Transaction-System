/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Banking_System;

/**
 *
 * @author Nadeesh Malaka
 */
public class WithdrawCommand implements Command {

    private BankAccount account;
    private double amount;

    public WithdrawCommand(BankAccount account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public boolean execute() {
        TransactionLogger.getInstance().log("Executing Withdrawal of $" + amount);
        return account.withdraw(amount);
    }

    @Override
    public void undo() {
        TransactionLogger.getInstance().log("Undoing Withdrawal of $" + amount);
        account.deposit(amount);
    }
}
