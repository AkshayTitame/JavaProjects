package com.arraylist;

import java.util.ArrayList;
import java.util.HashSet;

public class Demo
{
    public static void main(String[] args)
    {
        ArrayList<String> listOfFruit = new ArrayList<>();
        listOfFruit.add("Apple");
        listOfFruit.add("Mango");
        listOfFruit.add("Papaya");
        listOfFruit.add("Greps");
        listOfFruit.add("Apple");

        HashSet<String>fruits = new HashSet<>(listOfFruit);
        fruits.forEach(System.out::println);
    }
}
