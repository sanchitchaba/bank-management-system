package main.java.com.intuit.bank.exception;

public class InvalidOperationException extends BankManagementSystemException {
    public InvalidOperationException(int internalStatusCode, String message) {
        super(internalStatusCode, message);
    }
}
