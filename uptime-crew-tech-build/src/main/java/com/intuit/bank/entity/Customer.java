package main.java.com.intuit.bank.entity;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private final String customerId;
    private final String name;
    private List<String> accountNumbers;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.accountNumbers = new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<String> getAccountNumbers() {
        return accountNumbers;
    }
}
