package main.java.com.intuit.bank.exception;

public class BankManagementSystemException extends RuntimeException {
    private int internalStatusCode;

    public BankManagementSystemException(int internalStatusCode, String message) {
        super(message);
        this.internalStatusCode = internalStatusCode;
    }
}
