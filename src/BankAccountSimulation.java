import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Account {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected List<String> transaction;

    public Account(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.transaction = new ArrayList<>();
        transaction.add("Account created with balance: ");
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transaction.add("Deposit: " + amount + " | Balance: " + balance);
            System.out.println("Successfully deposit: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transaction.add("Withdrawn: " + amount + " | Balance: " + balance);
            System.out.println("Successfully withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public void showBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    public void showTransactions() {
        System.out.println("\n--- Transaction History ---");
        for (String t : transaction) {
            System.out.println(t);
        }
    }
}
class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }
    @Override
    public void showBalance() {
        double interest = balance * interestRate / 100;
        System.out.println("Balance (with interest): ₹" + (balance + interest));
    }
}

