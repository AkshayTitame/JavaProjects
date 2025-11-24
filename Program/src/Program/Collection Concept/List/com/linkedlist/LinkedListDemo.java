package com.linkedlist;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListDemo
{
    public static void main(String[] args) {
        LinkedList<Object> list = new LinkedList<>();
        list.add("Ravi");
        list.add("Vijay");
        list.add("Ravi");
        list.add(42);
        System.out.println("the first position of the Element : " +list.get(1));

        ListIterator<Object> li = list.listIterator();

        while(li.hasNext()){
            Object next = li.next();
            System.out.println(next);
        }


    }
}
