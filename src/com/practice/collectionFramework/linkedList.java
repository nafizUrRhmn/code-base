package com.practice.collectionFramework;

import java.util.LinkedList;
public class linkedList {
    public static void main(String[] args) {

        // create an empty linked list
        LinkedList<String> linkedList = new LinkedList<>();

        // use add() method to add elements in the linkedList
        linkedList.add("nafiz");
        linkedList.add("shoaib");
        linkedList.add("moktadir");

//        System.out.println("Retrieved Element is = " + linkedList.getFirst());

        System.out.println("Retrieved Element indexOf = " + linkedList.indexOf("shoaib"));


//        This method retrieves and removes the head (first element) of this list
//        System.out.println("poll = " + linkedList.poll());


        // let us print all the elements available in linkedList
//        for (Integer number : linkedList) {
//            System.out.println("Number = " + number);
//        }
    }
}
