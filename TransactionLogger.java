/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Banking_System;

/**
 *
 * @author Nadeesh Malaka
 */
public class TransactionLogger {
    private static TransactionLogger instance;

    private TransactionLogger() {
        System.out.println("--- Transaction Logger Initialized ---");
    }

    public static TransactionLogger getInstance() {
        if (instance == null) {
            instance = new TransactionLogger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}