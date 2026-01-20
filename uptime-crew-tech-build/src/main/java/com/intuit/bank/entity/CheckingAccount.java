package main.java.com.intuit.bank.entity;

import main.java.com.intuit.bank.enums.AccountType;

public class CheckingAccount extends Account {
    public CheckingAccount(String accNo, String customerId, double deposit) {
        super(accNo, customerId, AccountType.CHECKING, deposit);
    }

    @Override
    public boolean canWithdraw(double amount) {
        double fee = monthlyTransactionCount > 10 ? 2.5 : 0;
        return balance >= amount + fee;
    }

    @Override
    public double transactionFee() {
        return monthlyTransactionCount > 10 ? 2.5 : 0;
    }
}
