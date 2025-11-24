package com.linkedlist;


import java.util.LinkedList;


public class Demo
{
    public static void main(String[] args)
    {

        LinkedList<Object> listOfItem = new LinkedList<>();
        listOfItem.add("Akshay");
        listOfItem.add("Ravi");
        listOfItem.add("Ravi");
        listOfItem.add("Balu");
        listOfItem.add("Soham");
        listOfItem.add(null);
        listOfItem.add(42);


        System.out.println("1st Positon of Element is : "+listOfItem.get(1));

    }

}
