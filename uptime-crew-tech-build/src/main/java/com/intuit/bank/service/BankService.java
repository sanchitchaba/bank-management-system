package main.java.com.intuit.bank.service;

import main.java.com.intuit.bank.entity.Transaction;
import main.java.com.intuit.bank.enums.AccountType;

import java.time.YearMonth;
import java.util.List;

public interface BankService {
    String addCustomer(String name);
    String openAccount(String customerId, AccountType type, double deposit);

    void deposit(String accountNumber, double amount);
    void withdraw(String accountNumber, double amount);
    void transfer(String fromAccount, String toAccount, double amount);

    List<Transaction> generateMonthlyStatement(String accountNumber, YearMonth month);
    void runMonthEndBilling();
}
