package com.practice;

import com.practice.thread.Counter;
import com.practice.thread.LetterPrinter;
import com.practice.thread.NumberPrinter;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) throws InterruptedException {

//        NumberPrinter numberPrinter = new NumberPrinter();
//        numberPrinter.run();

//        Thread numberThread = new NumberPrinter();
//        Thread letterThread = new LetterPrinter();
//        Runnable numbers = new NumberPrinter();
//        Runnable letters = new LetterPrinter();
////
//        Thread numberThread = new Thread(numbers);
//        Thread letterThread = new Thread(letters);
//
//        numberThread.start();
//        letterThread.start();

        //////////////////////////////////
//        ExecutorService pool = Executors.newFixedThreadPool(2); // 2 threads in the pool
//
//        pool.execute(new NumberPrinter());
//        pool.execute(new LetterPrinter());
//
//        pool.shutdown();
       /////////////////////////////

        Counter counter = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) counter.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) counter.increment();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + counter.getCount()); // Should be 2000

    }
}
