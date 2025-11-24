package com.map;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;

public class Demo9
{
    public static void main(String[] args) {
        Hashtable<Integer,String> map = new Hashtable<>();
        map.put(1,"Java");
        map.put(2,"is");
        map.put(3,"Best");
        map.put(4,"language");
//        map.put(7,null);


        System.out.println(map);

        map.entrySet();

        for(Map.Entry m : map.entrySet())
        {
            System.out.println(m.getKey()+" : "+m.getValue());
        }

        Iterator<Map.Entry<Integer,String>> itr = map.entrySet().iterator();
        while(itr.hasNext()){
            Map.Entry<Integer,String> entry = itr.next();
            System.out.println(entry.getKey()+" =>"+entry.getValue());
        }







    }
}
