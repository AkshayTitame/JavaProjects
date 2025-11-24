package com.linkedlist;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo2
{
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.addFirst("Ravi");
        list.add("Rahul");
        list.addLast("Anand");
        System.out.println(list.getFirst());
        System.out.println(list.getLast());

        List<String> listofName = Arrays.asList("Ravi", "Rahul", "Aniket", "Rahul");
        LinkedList<String> names  = new LinkedList<>(listofName);
        names.forEach(na -> System.out.println(na));
    }
}
