package com.coursedesign.demo.a10reflectbank;

import java.lang.reflect.Method;

public class Test {
    public static void main(String[] args) throws NoSuchMethodException, ClassNotFoundException {
        Class<?> aClass = Class.forName("com.coursedesign.demo.a07bank.BankAccount");
        Method deposit = aClass.getMethod("deposit",double.class);
        System.out.println(deposit);

    }
}
