package com.map;

import java.util.SortedMap;
import java.util.TreeMap;

public class Demo11
{
    public static void main(String[] args) {
        SortedMap<Integer, String> sm = new TreeMap<>();
        sm.put(100,"Amit");
        sm.put(102,"Ravi");
        sm.put(102,"Vijay");
        sm.put(103,"Rahul");

        System.out.println("First Key : "+sm.firstKey());
        System.out.println("last Key : "+sm.lastKey());

        System.out.println("HeadMap : "+sm.headMap(102));
        System.out.println("tailMap : "+sm.tailMap(102));
        System.out.println("SubMap : "+sm.subMap(100,102));

        sm.forEach((key,value)-> System.out.println(key+" : "+value));
    }
}
