package main.java.com.intuit.bank.entity;

import main.java.com.intuit.bank.enums.AccountType;
import main.java.com.intuit.bank.enums.TransactionStatus;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private final String accountNumber;
    private final String customerId;
    private final AccountType accountType;
    protected double balance;
    protected int monthlyTransactionCount;
    private List<Transaction> transactionHistory;

    protected Account(String accNo, String customerId, AccountType type, double initialDeposit) {
        this.accountNumber = accNo;
        this.customerId = customerId;
        this.accountType = type;
        this.balance = initialDeposit;
        this.monthlyTransactionCount = 0;
        this.transactionHistory = new ArrayList<>();
    }

    public abstract boolean canWithdraw(double amount);
    public abstract double transactionFee();

    public void record(Transaction t) {
        transactionHistory.add(t);

        if (t.getStatus() == TransactionStatus.SUCCESS) {
            monthlyTransactionCount++;
        }
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance (double balance) {
        this.balance = balance;
        return;
    }

    public void resetMonthlyCounter() {
        monthlyTransactionCount = 0;
    }
}
