package com.arraylist;

import java.util.*;

public class Demo1
{
    public static void main(String[] args) {
        ArrayList<String> cites = new ArrayList<>(10);
        cites.add("Mumbai");
        cites.add("Pune");
        cites.add("Nagpur");
        cites.add("Nimbral");
        cites.add("Akole");

        System.out.println("Before Sorting : "+cites);

//        Iterator<String> listOfcites = cites.iterator();
//        while (listOfcites.hasNext())
//        {
//            String city = listOfcites.next();
//            listOfcites.remove();
//            System.out.println(city);
//        }

        System.out.println("After Sorting the list: ");
//        Collections.sort(cites);
        System.out.println(cites);

        System.out.println("After sorting the list : ");
        cites.sort((s1,s2)->s1.compareTo(s2));
        System.out.println(cites);

    }

}
