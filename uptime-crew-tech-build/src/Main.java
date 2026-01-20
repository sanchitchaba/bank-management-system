import main.java.com.intuit.bank.enums.AccountType;
import main.java.com.intuit.bank.exception.InsufficientBalanceException;
import main.java.com.intuit.bank.service.BankService;
import main.java.com.intuit.bank.service.impl.BankServiceImpl;

import java.time.YearMonth;

public class Main {
    public static void main(String[] args) {
        BankService bankService = new BankServiceImpl();

        // --------------------
        // Create Customers
        // --------------------
        String c1 = bankService.addCustomer("Alice");
        String c2 = bankService.addCustomer("Bob");
        String c3 = bankService.addCustomer("Charlie");

        // --------------------
        // Open 5 Accounts
        // --------------------
        String a1 = bankService.openAccount(c1, AccountType.CHECKING, 1000);
        String a2 = bankService.openAccount(c1, AccountType.SAVINGS, 2000);
        String a3 = bankService.openAccount(c2, AccountType.CHECKING, 500);
        String a4 = bankService.openAccount(c2, AccountType.SAVINGS, 1500);
        String a5 = bankService.openAccount(c3, AccountType.CHECKING, 300);

        // --------------------
        // Perform Transactions (25 total)
        // --------------------
        try {
            bankService.deposit(a1, 200);                // 1
            bankService.withdraw(a1, 100);               // 2
            bankService.withdraw(a1, 50);                // 3
            bankService.deposit(a2, 300);                // 4
            bankService.withdraw(a2, 200);               // 5
            bankService.transfer(a1, a3, 150);           // 6
            bankService.deposit(a3, 100);                // 7
            bankService.withdraw(a3, 50);                // 8
            bankService.transfer(a3, a4, 200);           // 9
            bankService.deposit(a4, 400);                // 10
            bankService.withdraw(a4, 100);               // 11
            bankService.deposit(a5, 500);                // 12
            bankService.withdraw(a5, 200);               // 13
            bankService.transfer(a5, a1, 100);           // 14
            bankService.deposit(a1, 300);                // 15
            bankService.withdraw(a1, 50);                // 16
            bankService.withdraw(a2, 50);                // 17
            bankService.withdraw(a2, 50);                // 18
            bankService.withdraw(a2, 50);                // 19
            bankService.withdraw(a2, 50);                // 20

            // --------------------
            // Failed Transactions
            // --------------------
            bankService.withdraw(a2, 2000);              // 21 (min balance violation)
            bankService.withdraw(a2, 100);               // 22 (withdrawal limit)
            bankService.transfer(a5, a4, 5000);          // 23 (insufficient balance)
            bankService.withdraw(a3, 2000);              // 24
            bankService.transfer(a1, a2, 10000);         // 25

        } catch (InsufficientBalanceException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }

        // --------------------
        // Month-End Processing
        // --------------------
        bankService.runMonthEndBilling();

        // --------------------
        // Generate Monthly Statement
        // --------------------
        System.out.println(
                bankService.generateMonthlyStatement(a1, YearMonth.now())
        );

        System.out.println("Demo completed successfully.");
    }
}