# Java Banking System

## 1. Project Description
The Java Banking System is a simple banking application developed using Java. It demonstrates object-oriented programming, multithreading, synchronization, exception handling, and Java Applet functionality.

## 2. Project Features
- Deposit money into a bank account.
- Withdraw money from a bank account.
- Check the account balance.
- Handle insufficient funds using a custom exception.
- Handle invalid keyboard input.
- Execute transactions using multiple threads.
- Synchronize banking transactions.
- Use wait() and notifyAll() for inter-thread communication.
- Display banking information using a Java Applet.

## 3. Technologies Used
- Java
- Java AWT
- HTML
- Visual Studio Code
- Git and GitHub

## 4. Project Files
| File | Description |
|---|---|
| BankAccount.java | Manages account balances and transactions. |
| BankAccountSystem.java | Main application. |
| Depositor.java | Handles deposit operations. |
| Withdrawer.java | Handles withdrawal operations. |
| InsufficientFundsException.java | Custom exception class. |
| BankApplet.java | Java Applet interface. |
| BankApplet.html | HTML page for the Applet. |

## 5. How to Run

Compile the Java files:

    javac *.java

Run the banking application:

    java BankAccountSystem

Run the Applet using JDK 8:

    appletviewer BankApplet.html

## 6. Developer
Gerald Ngundumu

## 7. Academic Purpose
This project was developed as part of the Programming in Java assignment.
## 8. Transaction Process

The banking system follows these steps:

1. The user enters the account holder's name.
2. The user enters the initial account balance.
3. The user specifies the deposit amount.
4. The user specifies the withdrawal amount.
5. The deposit thread performs the deposit.
6. The withdrawal thread performs the withdrawal.
7. Synchronization ensures safe access to the account balance.
8. The system displays the final account balance.