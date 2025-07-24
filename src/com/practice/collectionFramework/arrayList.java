package com.practice.collectionFramework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
//The Java ArrayList class provides resizable-array and implements the List interface

public class arrayList {


        public static void main(String args[]) {

            String[] something = new String[10];
            List<String> something2= new ArrayList<>();
            // create an array list
            ArrayList al = new ArrayList();
            System.out.println("Initial size of al: " + al.size());

            // add elements to the array list
            al.add("C");
            al.add("A");
            al.add("E");
            al.add("B");
            al.add("D");
            al.add("F");
            al.add(1, "A2");
            System.out.println("Size of al after additions: " + al.size());
            al.addAll(2,al);
            System.out.println("Size of al after additions add all: " + al.size());
            ArrayList<Integer> arrayList2 = (ArrayList<Integer>)al.clone();


            System.out.println("Size of arrayList2 clone: " + arrayList2.size());

//----------------------------------------------------------------ensureCapacity
            al.ensureCapacity(100);
            System.out.println("Size of al after additions ensureCapacity: " + al.size());

            // display the array list
            System.out.println("Contents of al: " + al);
//-------------------------------------------------------------- remove
            // Remove elements from the array list
            al.remove("F");
            al.remove(2);
            System.out.println("Size of al after deletions: " + al.size());
            System.out.println("Contents of al: " + al);

//------------------------------------------------------------------- iterator
            Iterator<String> iterator = al.iterator();
            System.out.println("iterator");
            iterator.forEachRemaining(i -> System.out.println(i));
        }
}
