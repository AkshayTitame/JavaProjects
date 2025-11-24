package com.set;

import java.util.NavigableSet;
import java.util.TreeSet;

public class Demo
{
    public static void main(String[] args) {
        NavigableSet<Integer> ns = new TreeSet<>();
        ns.add(1);
        ns.add(2);
        ns.add(3);
        ns.add(4);
        ns.add(5);
        ns.add(6);
        ns.add(7);
        System.out.println(ns.lower(3));  // just below than the specified element or null
        System.out.println(ns.floor(8));  // Equal less or null
        System.out.println(ns.higher(3)); // just greate than specified element or null
        System.out.println(ns.ceiling(3)); // Equal or greater or null
    }
}
