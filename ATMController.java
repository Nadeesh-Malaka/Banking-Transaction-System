/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Banking_System;

/**
 *
 * @author Nadeesh Malaka
 */
import java.util.Stack;

public class ATMController {
    private Stack<Command> history = new Stack<>();

    public void executeCommand(Command cmd) {
        if (cmd.execute()) {
            history.push(cmd);
        }
    }

    public void pressUndo() {
        if (!history.isEmpty()) {
            System.out.println("\n>>> UNDOING LAST TRANSACTION <<<");
            Command last = history.pop();
            last.undo();
        } else {
            System.out.println("No transactions to undo.");
        }
    }
}