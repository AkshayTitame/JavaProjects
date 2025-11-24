package com.collection_methods_11.Collection;

import java.util.*;
import java.util.function.Consumer;

public class PrintMethods
{
    public static void main(String[] args) {
        Vector<String> listOfCity = new Vector<>();
        listOfCity.add("Mumbai");
        listOfCity.add("Pune");
        listOfCity.add("Nashik");
        listOfCity.add("Nagpur");
        listOfCity.add("Hyed");

        System.out.println(" 1) Using the toString Method");
        System.out.println(listOfCity);

        System.out.println(" 2) By using Ordinary for Loop");
        for(int i = 0; i<listOfCity.size();i++)
        {

            System.out.println(listOfCity.get(i));
        }

        System.out.println(" 3) By Using for Each loop");

        for(String str : listOfCity)
        {
            System.out.println(str);
        }

        System.out.println(" 4) By Using Enumeration interface ");

        Enumeration<String> enu = listOfCity.elements();  // Enumeration is the interface it will contain the the two pridefine method is called the elements it is static method and return the Factory mehtod

        while (enu.hasMoreElements())             // in this method checking the index of 0 is element is there or not if the Element is there the it will return true if the element is not there the it will return false
        {
            System.out.println(enu.nextElement());   // in this method print the index wise element and shift the Cursor in the next Line
        }

        System.out.println(" 5) By using the Iterator interface");

        Iterator<String> it = listOfCity.iterator();

        while (it.hasNext()){
            System.out.println(it.next());
        }
        System.out.println("6) By using the ListIterator interface");

        ListIterator lt = listOfCity.listIterator();

        System.out.println("It is Foreword Direction");

        while (lt.hasNext())
        {
            System.out.println(lt.next());
        }

        System.out.println("It is Backword Direction");
        while (lt.hasPrevious())
        {
            System.out.println(lt.previous());
        }

        System.out.println("7)  By Using Spliterator Interface ");

        Spliterator<String> spliterator = listOfCity.spliterator();

        spliterator.forEachRemaining(city -> System.out.println(city));

        System.out.println(" 8) By Using for Each method ");

        listOfCity.forEach(city-> System.out.println(city));

        System.out.println("9) By Using Method Reference");
        listOfCity.forEach(System.out::println);

        System.out.println("10) By Using Stream() method of Collection : ");
        listOfCity.stream().forEach(System.out::println);

        System.out.println("11) By Using parallelStream() method of Collection: ");

        listOfCity.parallelStream().forEach(System.out::println);



    }
}
