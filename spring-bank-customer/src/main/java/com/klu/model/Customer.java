package com.klu.model;

public class Customer {

    private String customerId;
    private String name;

    // Account details (NO association)
    private String accountNo;
    private String branch;
    private double balance;

    // setters (Spring uses these)
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // method to print data
    public void print() {
        System.out.println(
            customerId + " | " + name +
            " | AccNo: " + accountNo +
            " | Branch: " + branch +
            " | Balance: " + balance
        );
    }
}
