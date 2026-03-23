# Banking Transaction System 🏦

A console-based Java application developed to demonstrate the practical implementation of Object-Oriented Design Patterns. This project allows users to perform basic banking operations while ensuring data consistency and providing a transaction rollback feature.

## 🛠️ Design Patterns Implemented

1. **Singleton Pattern (Creational):** - Used in `TransactionLogger` to ensure all system logs are written by a single, globally accessible instance.
   - Used in `BankAccount` to prevent the creation of multiple conflicting account instances, maintaining a single shared state.

2. **Command Pattern (Behavioral):**
   - Encapsulates every user action (`DepositCommand`, `WithdrawCommand`, `CheckBalanceCommand`) into separate objects.
   - Enables the Invoker (`ATMController`) to store a history of executed transactions in a Stack, which allows users to safely **Undo** their last operation.

## 🚀 Features
- **Deposit Funds:** Add money to the account securely.
- **Withdraw Funds:** Withdraw money with insufficient balance validation.
- **Check Balance:** View the current account balance and owner details.
- **Undo Transaction:** Seamlessly reverse the last performed deposit or withdrawal.

## 💻 How to Run
1. Clone the repository or download the `.java` files.
2. Compile the files using any standard Java IDE (NetBeans, IntelliJ, Eclipse) or via the terminal using `javac *.java`.
3. Run the `Main.java` file to start the interactive console application.

---
**Developed By:**  Nadeesh Malaka Chathuranga (W.N.M. Chathuranga)
* Student Number: UWU/ICT/21/010
* Uva Wellassa University of Sri Lanka
