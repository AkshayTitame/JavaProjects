package com.linkedlist;

import java.util.LinkedList;

public class Demo5ReverseStringElement
{
    public static void main(String[] args) {
        LinkedList<String> listOfItem = new LinkedList<>();

        listOfItem.add("Ravi");
        listOfItem.add("Rushi");
        listOfItem.add("Balu");
        listOfItem.add("Akshay");
        listOfItem.add("Kunal");

        System.out.println(listOfItem);

//        LinkedList<String> reversed = listOfItem.reversed();
        System.out.println(listOfItem.reversed());

//        LinkedList<Integer>listOfNumber = new LinkedList<>();
    }
}
