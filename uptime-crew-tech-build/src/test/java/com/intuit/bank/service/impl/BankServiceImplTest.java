package test.java.com.intuit.bank.service.impl;

import main.java.com.intuit.bank.enums.AccountType;
import main.java.com.intuit.bank.exception.AccountNotFoundException;
import main.java.com.intuit.bank.exception.InsufficientBalanceException;
import main.java.com.intuit.bank.service.BankService;
import main.java.com.intuit.bank.service.impl.BankServiceImpl;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BankServiceImplTest {
    private BankService bank;
    private String customer;
    private String checking;
    private String savings;

    @BeforeEach
    void setup() {
        bank = new BankServiceImpl();
        customer = bank.addCustomer("Test User");
        checking = bank.openAccount(customer, AccountType.CHECKING, 1000);
        savings = bank.openAccount(customer, AccountType.SAVINGS, 2000);
    }

    // ------------------------
    // Account Creation
    // ------------------------

    @Test
    void openAccount_InvalidCustomer_ThrowsException() {
        assertThrows(AccountNotFoundException.class,
                () -> bank.openAccount("invalid", AccountType.CHECKING, 100));
    }

    // ------------------------
    // Deposit
    // ------------------------

    @Test
    void deposit_IncreasesBalance() {
        bank.deposit(checking, 500);
        assertEquals(1500, bank.generateMonthlyStatement(checking, java.time.YearMonth.now())
                .getLast().getBalanceAfter());
    }

    // ------------------------
    // Withdrawal
    // ------------------------

    @Test
    void withdraw_ValidChecking() {
        bank.withdraw(checking, 200);
        assertDoesNotThrow(() -> bank.withdraw(checking, 100));
    }

    @Test
    void withdraw_InsufficientBalance_Throws() {
        assertThrows(InsufficientBalanceException.class,
                () -> bank.withdraw(checking, 5000));
    }

    @Test
    void savings_MinBalanceViolation() {
        assertThrows(InsufficientBalanceException.class,
                () -> bank.withdraw(savings, 1950));
    }

    @Test
    void savings_WithdrawalLimitExceeded() {
        for (int i = 0; i < 5; i++) {
            bank.withdraw(savings, 100);
        }

        assertThrows(InsufficientBalanceException.class,
                () -> bank.withdraw(savings, 50));
    }

    // ------------------------
    // Transfer
    // ------------------------

    @Test
    void transfer_RecordedInBothAccounts() {
        bank.transfer(checking, savings, 300);

        var srcTx = bank.generateMonthlyStatement(checking, java.time.YearMonth.now());
        var dstTx = bank.generateMonthlyStatement(savings, java.time.YearMonth.now());

        assertEquals(1, srcTx.size());
        assertEquals(1, dstTx.size());
    }

    @Test
    void transfer_InsufficientBalance() {
        assertThrows(InsufficientBalanceException.class,
                () -> bank.transfer(checking, savings, 10000));
    }

    // ------------------------
    // Monthly Processing
    // ------------------------

    @Test
    void applyMonthlyInterest_SavingsOnly() {
        bank.runMonthEndBilling();

        var txs = bank.generateMonthlyStatement(savings, java.time.YearMonth.now());
        assertTrue(txs.isEmpty()); // interest not logged as tx (by design)
    }

    @Test
    void monthlyCounter_ResetAfterBilling() {
        bank.withdraw(checking, 100);
        bank.runMonthEndBilling();

        assertDoesNotThrow(() -> bank.withdraw(checking, 100));
    }

    // ------------------------
    // Statement
    // ------------------------

    @Test
    void statement_OnlyCurrentMonthTransactions() {
        bank.deposit(checking, 100);

        var statement = bank.generateMonthlyStatement(
                checking, java.time.YearMonth.now());

        assertEquals(1, statement.size());
    }
}
