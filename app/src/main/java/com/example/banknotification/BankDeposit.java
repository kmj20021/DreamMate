package com.example.banknotification;

public class BankDeposit {
    public String type;
    public String sender;
    public String amount;
    public String account;
    public String balance;
    public String date;

    public BankDeposit(String type, String sender, String amount, String account, String balance, String date) {
        this.type = type;
        this.sender = sender;
        this.amount = amount;
        this.account = account;
        this.balance = balance;
        this.date = date;
    }
}