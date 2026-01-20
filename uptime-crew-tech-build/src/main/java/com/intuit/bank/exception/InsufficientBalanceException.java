package main.java.com.intuit.bank.exception;

public class InsufficientBalanceException extends BankManagementSystemException {
    public InsufficientBalanceException(int internalStatusCode, String message) {
        super(internalStatusCode, message);
    }
}
