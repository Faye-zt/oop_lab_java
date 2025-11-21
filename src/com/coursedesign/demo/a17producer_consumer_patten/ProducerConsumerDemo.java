package com.coursedesign.demo.a17producer_consumer_patten;

public class ProducerConsumerDemo {
    private static final int BUFFER_MAXSIZE = 5;
    private static final Object[] buffer = new Object[BUFFER_MAXSIZE];
    private static int count = 0;
    private static int in = 0;
    private static int out = 0;
    private static final Object lock = new Object();

    public void produce(Object item){
        synchronized (lock){
            while(count == BUFFER_MAXSIZE){
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            buffer[in] = item;
            in = (in + 1) % BUFFER_MAXSIZE;
            count++;
            System.out.println(Thread.currentThread().getName() + " produce " + item + " | count" + count);
            lock.notifyAll();
        }
    }

    public void consume(){
        synchronized (lock){
            while(count == 0){
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            Object item = buffer[out];
            out = (out + 1) % BUFFER_MAXSIZE;
            count--;
            System.out.println(Thread.currentThread().getName() + " consume " + item + " | count" + count);
            lock.notifyAll();
        }
    }

    public static void main(String[] args) {
        ProducerConsumerDemo pc = new ProducerConsumerDemo();

        Thread producer1 = new Thread(() -> {
            for (int i = 0; i < 8; i++) {
                pc.produce(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Producer-1");

        Thread producer2 = new Thread(() -> {
            for (int i = 0; i < 8; i++) {
                pc.produce(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Producer-2");

        Thread consumer1 = new Thread(() -> {
            for (int i = 0; i < 8; i++) {
                pc.consume();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Consumer-1");

        Thread consumer2 = new Thread(() -> {
            for (int i = 0; i < 8; i++) {
                pc.consume();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Consumer-2");

        producer1.start();
        producer2.start();
        consumer1.start();
        consumer2.start();

        try {
            producer1.join();
            producer2.join();
            consumer1.join();
            consumer2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("All threads finished.");
    }
}
