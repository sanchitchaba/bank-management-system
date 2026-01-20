package test.java.com.intuit.bank.entity;

import main.java.com.intuit.bank.entity.CheckingAccount;
import main.java.com.intuit.bank.entity.Transaction;
import main.java.com.intuit.bank.enums.TransactionStatus;
import main.java.com.intuit.bank.enums.TransactionType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CheckingAccountTest {
    private Transaction successTx() {
        return new Transaction(null, TransactionType.WITHDRAWAL, 10, 100, 90, TransactionStatus.SUCCESS, "OK");
    }

    @Test
    void firstTenTransactions_NoFee() {
        CheckingAccount acc = new CheckingAccount("A1", "C1", 1000);

        for (int i = 0; i < 10; i++) {
            acc.record(successTx());
        }

        assertEquals(0.0, acc.transactionFee());
    }

    @Test
    void afterTenTransactions_FeeApplied() {
        CheckingAccount acc = new CheckingAccount("A1", "C1", 1000);

        for (int i = 0; i < 11; i++) {
            acc.record(successTx());
        }

        assertEquals(2.5, acc.transactionFee());
    }

    @Test
    void canWithdraw_WithFeeEnoughBalance() {
        CheckingAccount acc = new CheckingAccount("A1", "C1", 100);

        for (int i = 0; i < 11; i++) {
            acc.record(successTx());
        }

        assertTrue(acc.canWithdraw(97.5)); // 97.5 + 2.5 = 100
    }

    @Test
    void cannotWithdraw_InsufficientForFee() {
        CheckingAccount acc = new CheckingAccount("A1", "C1", 100);

        for (int i = 0; i < 11; i++) {
            acc.record(successTx());
        }

        assertFalse(acc.canWithdraw(98)); // 98 + 2.5 > 100
    }
}
