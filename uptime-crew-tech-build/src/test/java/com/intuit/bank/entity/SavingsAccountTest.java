package test.java.com.intuit.bank.entity;

import main.java.com.intuit.bank.entity.SavingsAccount;
import main.java.com.intuit.bank.entity.Transaction;
import main.java.com.intuit.bank.enums.TransactionStatus;
import main.java.com.intuit.bank.enums.TransactionType;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SavingsAccountTest {
    private Transaction successWithdrawal() {
        return new Transaction(null, TransactionType.WITHDRAWAL, 100, 1000, 900, TransactionStatus.SUCCESS, "OK");
    }

    @Test
    void cannotWithdraw_BelowMinimumBalance() {
        SavingsAccount acc = new SavingsAccount("A1", "C1", 150);

        assertFalse(acc.canWithdraw(60)); // would leave < 100
    }

    @Test
    void cannotWithdraw_AfterFiveWithdrawals() {
        SavingsAccount acc = new SavingsAccount("A1", "C1", 1000);

        for (int i = 0; i < 5; i++) {
            acc.record(successWithdrawal());
        }

        assertFalse(acc.canWithdraw(100));
    }

    @Test
    void canWithdraw_ValidScenario() {
        SavingsAccount acc = new SavingsAccount("A1", "C1", 1000);

        assertTrue(acc.canWithdraw(200));
    }

    @Test
    void applyMonthlyInterest_IncreasesBalance() {
        SavingsAccount acc = new SavingsAccount("A1", "C1", 1000);

        acc.applyMonthlyInterest();

        assertEquals(1020, acc.getBalance(), 0.001);
    }
}
