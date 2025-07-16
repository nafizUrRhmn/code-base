package com.practice.thread;

public class LetterPrinter extends Thread{
    @Override
    public void run() {
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            System.out.println("Letter: " + ch + " | Thread ID: " + Thread.currentThread().getId());
        }

    }
}
