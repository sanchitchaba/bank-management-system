package main.java.com.intuit.bank.service.impl;

import main.java.com.intuit.bank.entity.*;
import main.java.com.intuit.bank.enums.AccountType;
import main.java.com.intuit.bank.enums.TransactionStatus;
import main.java.com.intuit.bank.enums.TransactionType;
import main.java.com.intuit.bank.exception.AccountNotFoundException;
import main.java.com.intuit.bank.exception.InsufficientBalanceException;
import main.java.com.intuit.bank.service.BankService;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class BankServiceImpl implements BankService {
    private final Map<String, Customer> customers = new HashMap<>();
    private final Map<String, Account> accounts = new HashMap<>();

    @Override
    public String addCustomer(String name) {
        String id = UUID.randomUUID().toString();
        customers.put(id, new Customer(id, name));
        return id;
    }

    @Override
    public String openAccount(String customerId, AccountType type, double deposit) {
        if (!customers.containsKey(customerId)) {
            throw new AccountNotFoundException(1001, "Customer not found");
        }

        String accNo = UUID.randomUUID().toString();
        Account acc = (type == AccountType.CHECKING)
                ? new CheckingAccount(accNo, customerId, deposit)
                : new SavingsAccount(accNo, customerId, deposit);

        accounts.put(accNo, acc);
        customers.get(customerId).getAccountNumbers().add(accNo);
        return accNo;
    }

    @Override
    public void deposit(String accNo, double amount) {
        Account acc = getAccount(accNo);
        double before = acc.getBalance();
        acc.setBalance(before + amount);

        acc.record(new Transaction(null,
                TransactionType.DEPOSIT,
                amount, before, acc.getBalance(),
                TransactionStatus.SUCCESS, "OK"));
    }

    @Override
    public void withdraw(String accNo, double amount) {
        Account acc = getAccount(accNo);

        if (!acc.canWithdraw(amount)) {
            throw new InsufficientBalanceException(1002, "Withdrawal rules violated");
        }

        double before = acc.getBalance();
        acc.setBalance(before - (amount + acc.transactionFee()));

        acc.record(new Transaction(null,
                TransactionType.WITHDRAWAL,
                amount, before, acc.getBalance(),
                TransactionStatus.SUCCESS, "OK"));
    }

    @Override
    public void transfer(String from, String to, double amount) {
        Account src = getAccount(from);
        Account dst = getAccount(to);

        if (!src.canWithdraw(amount)) {
            throw new InsufficientBalanceException(1002, "Transfer failed");
        }

        String correlationId = UUID.randomUUID().toString();

        double srcBefore = src.getBalance();
        double dstBefore = dst.getBalance();

        src.setBalance(srcBefore - amount);
        dst.setBalance(dstBefore + amount);

        src.record(new Transaction(correlationId,
                TransactionType.TRANSFER,
                amount, srcBefore, src.getBalance(),
                TransactionStatus.SUCCESS, "Debited"));

        dst.record(new Transaction(correlationId,
                TransactionType.TRANSFER,
                amount, dstBefore, dst.getBalance(),
                TransactionStatus.SUCCESS, "Credited"));
    }

    @Override
    public List<Transaction> generateMonthlyStatement(String accNo, YearMonth month) {
        Account acc = getAccount(accNo);
        LocalDateTime start = month.atDay(1).atStartOfDay();
        LocalDateTime end = month.atEndOfMonth().atTime(23, 59, 59);

        return acc.getTransactionHistory().stream()
                .filter(tx -> !tx.getTimestamp().isBefore(start)
                        && !tx.getTimestamp().isAfter(end))
                .toList();
    }

    @Override
    public void runMonthEndBilling() {
        for (Account acc : accounts.values()) {
            if (acc instanceof SavingsAccount sa) {
                sa.applyMonthlyInterest();
            }
            acc.resetMonthlyCounter();
        }
    }

    private Account getAccount(String accNo) {
        if (!accounts.containsKey(accNo)) {
            throw new AccountNotFoundException(1003, "Account not found");
        }
        return accounts.get(accNo);
    }
}
