package main.java.com.intuit.bank.entity;

import main.java.com.intuit.bank.enums.AccountType;

public class SavingsAccount extends Account {
    public SavingsAccount(String accNo, String customerId, double deposit) {
        super(accNo, customerId, AccountType.SAVINGS, deposit);
    }

    @Override
    public boolean canWithdraw(double amount) {
        return monthlyTransactionCount < 5 && balance - amount >= 100;
    }

    @Override
    public double transactionFee() {
        return 0;
    }

    public void applyMonthlyInterest() {
        balance += balance * 0.02;
    }
}
