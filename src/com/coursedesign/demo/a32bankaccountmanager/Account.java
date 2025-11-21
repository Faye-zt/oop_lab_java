package com.coursedesign.demo.a32bankaccountmanager;

import java.io.Serializable;

public class Account implements Serializable{
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private double balance;

    public Account(int id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    // getter
    public int getId() {return id;}
    public String getName() {return name;}
    public double getBalance() {return balance;}

    //deposit
    public void deposit(double amount){
        if (amount > 0) balance += amount;
    }

    //withdraw
    public boolean withdraw(double amount){
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    //toString
    @Override
    public String toString() {
        return "account{id :" + this.id + ", name :" + this.name + ", balance :" + this.balance + "}";
    }
}
