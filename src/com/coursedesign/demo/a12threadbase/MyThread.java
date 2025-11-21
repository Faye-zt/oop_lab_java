package com.coursedesign.demo.a12threadbase;

public class MyThread extends Thread{
    public void run(){
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}
