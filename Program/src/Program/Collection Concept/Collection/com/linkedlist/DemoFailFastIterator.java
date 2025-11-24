package com.linkedlist;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class DemoFailFastIterator
{
    public static void main(String[] args)
    {
        LinkedList<String> list = new LinkedList<>();
        list.add("Ravi");
        list.add("Rushi");
        list.add("Balu");
        list.add("Akshay");
        list.add("Kunal");

//        list.forEach(System.out::println);
//
//
//        ListIterator<String> lt = list.listIterator();
//
//        while (lt.hasNext())
//        {
//            String name = lt.next();
//            if(name.equals("Rushi"))
//            {
//                lt.remove();
//            }
//            else if (name.equals("Akshay"))
//            {
//                lt.add("Krishna");
//            }
//            else if (name.equals("Kunal"))
//            {
//                lt.set("Rahul");
//            }
//        }
//
//        System.out.println("New Name list is : ");
//        list.forEach(System.out::println);

        Iterator<String> l = list.iterator();


        while (l.hasNext()){
            String names = l.next();
            if(names.equals("Ravi"))
            {
              list.add("Vikram");
            }
        }

        System.out.println("After Adding new Element : ");
        list.forEach(System.out::println);


    }
}
