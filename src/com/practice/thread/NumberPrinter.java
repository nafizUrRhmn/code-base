package com.practice.thread;

public class NumberPrinter extends Thread{
    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("Number: " + i + " | Thread ID: " + Thread.currentThread().getId());
        }
    }
}
