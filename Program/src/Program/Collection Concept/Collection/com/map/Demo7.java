package com.map;

import java.util.Map;
import java.util.TreeMap;

public class Demo7
{
    public static void main(String[] args) {
        TreeMap<Integer,String> t = new TreeMap<>();
        t.put(4,"Ravi");
        t.put(1,"Aswin");
        t.put(7,"Dinesh");
        t.put(9,"Aswin");
        t.put(2,"Ravi");
        t.put(5,null);
//        System.out.println(t);

//        t.forEach((key,val)-> System.out.println(key+" : "+val));

        for(Map.Entry<Integer,String> entry : t.entrySet())
        {
            System.out.println(entry.getKey()+" : "+entry.getValue());

        }
    }
}
