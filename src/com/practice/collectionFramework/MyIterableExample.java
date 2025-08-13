package com.practice.collectionFramework;

import java.util.ArrayList;
import java.util.List;

public class MyIterableExample {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");

        // The List interface implements Iterable, allowing for-each loop
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
