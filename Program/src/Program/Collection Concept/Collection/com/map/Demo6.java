package com.map;

import java.util.TreeMap;

public class Demo6
{
    public static void main(String[] args) {
        TreeMap<Object,String> t = new TreeMap<>();
        t.put(4,"Ravi");
        t.put(1,"Aswin");
        t.put(7,"Dinesh");
        t.put(9,"Aswin");
        t.put(2,"Ravi");
        t.put(5,null);
        System.out.println(t);
        TreeMap<String,String> tm = new TreeMap<>();

        tm.put("Ravi","Pooja");
        tm.put("Aswin","Rani");
        tm.put("Dinesh","Ravi");
        tm.put("Aswin","sopan");
        tm.put("Ravi","Mahi");
        tm.put("Kartik",null);
        System.out.println(tm);

    }
}
