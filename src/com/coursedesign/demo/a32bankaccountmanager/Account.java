package com.coursedesign.demo.a32bankaccountmanager;

public class Account {
    private int id;
    private String name;
    private double balance;

    public Account() {
    }

    public Account(int id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public int getId() {return id;}
    public String getName() {return name;}
    public double getBalance() {return balance;}

    public void deposit(double amount){
        if (amount > 0) balance += amount;
    }

    public void withdraw(double amount){
        if (amount > 0 && amount <= balance) balance -= amount;
    }

    @Override
    public String toString() {
        return "account{id :" + this.id + ", name :" + this.name + ", balance :" + this.balance + "}";
    }
}
