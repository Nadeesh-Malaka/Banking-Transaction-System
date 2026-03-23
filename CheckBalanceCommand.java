/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Banking_System;

/**
 *
 * @author Nadeesh Malaka
 */
public class CheckBalanceCommand implements Command {

    private BankAccount account;

    public CheckBalanceCommand(BankAccount account) {
        this.account = account;
    }

    @Override
    public boolean execute() {
        TransactionLogger.getInstance().log("User checked account balance.");
        account.checkBalance();
        return false; // Don't add to undo history
    }

    @Override
    public void undo() {
        // Nothing to undo
    }
}
