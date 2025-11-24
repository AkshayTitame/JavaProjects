package com.linkedlist;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Demo3
{
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("Ravi");
        list.add("Rushi");
        list.add("Balu");
        list.add("Akshay");
        list.add("Kunal");

        System.out.println(list.getFirst());
        System.out.println(list.getLast());


        System.out.println(list.removeFirst());
        System.out.println(list.removeLast());

        System.out.println(list);

        List<String> listOfName = Arrays.asList("Ravi","Balu","Rushi","Akshay","Kunal");

        LinkedList<String> listofElement = new LinkedList<>(listOfName);

        listofElement.forEach(System.out::println);
    }
}
