package main.java.com.intuit.bank.entity;

import main.java.com.intuit.bank.enums.TransactionStatus;
import main.java.com.intuit.bank.enums.TransactionType;

import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {
    private final String transactionId;
    private final String correlationId;
    private final LocalDateTime timestamp;
    private final TransactionType type;
    private final double amount;
    private final double balanceBefore;
    private final double balanceAfter;
    private TransactionStatus status;
    private String reason;

    public Transaction(String correlationId, TransactionType type, double amount, double before, double after, TransactionStatus status, String reason) {
        this.transactionId = UUID.randomUUID().toString();
        this.correlationId = correlationId;
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceBefore = before;
        this.balanceAfter = after;
        this.status = status;
        this.reason = reason;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public double getBalanceAfter () {
        return balanceAfter;
    }
}
