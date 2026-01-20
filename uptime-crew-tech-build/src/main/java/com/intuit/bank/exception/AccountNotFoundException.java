package main.java.com.intuit.bank.exception;

public class AccountNotFoundException extends BankManagementSystemException {
    public AccountNotFoundException(int internalStatusCode, String message) {
        super(internalStatusCode, message);
    }
}
