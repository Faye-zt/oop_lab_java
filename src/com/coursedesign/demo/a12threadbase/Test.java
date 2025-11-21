package com.coursedesign.demo.a12threadbase;

public class Test {
    public static void main(String[] args) {
        MyThread myThread = new MyThread();
        myThread.start();
        for(int i = 65; i <= 74; i++){
            System.out.println((char)i);
        }
    }
}
