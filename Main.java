/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Banking_System;

/**
 *
 * @author Nadeesh Malaka
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("    BANKING TRANSACTION SYSTEM");
        System.out.println("======================================\n");

        BankAccount bank = BankAccount.getInstance("Nadeesh Malaka", 1000.00);
        ATMController atm = new ATMController();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Undo Last Transaction");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: $");
                    double dep = scanner.nextDouble();
                    atm.executeCommand(new DepositCommand(bank, dep));
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: $");
                    double wd = scanner.nextDouble();
                    atm.executeCommand(new WithdrawCommand(bank, wd));
                    break;
                case 3:
                    atm.executeCommand(new CheckBalanceCommand(bank));
                    break;
                case 4:
                    atm.pressUndo();
                    break;
                case 5:
                    System.out.println("Thank you for using the system!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
