package com.practice.collectionFramework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MyIteratorExample {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        // Obtain an Iterator from the Iterable (List)
        Iterator<Integer> iterator = numbers.iterator();

        // Use the Iterator to traverse the collection
        while (iterator.hasNext()) {
            Integer number = iterator.next();
            System.out.println(number);
        }
    }
}
