package com.map;

import java.util.HashMap;
import java.util.Map;

public class Demo2
{
    public static void main(String[] args)
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",5);

        System.out.println(map.computeIfAbsent("A", key -> 100));
        System.out.println(map.computeIfAbsent("A",key -> 500));
        System.out.println(map.computeIfAbsent(null,key -> 500));

        System.out.println(map.merge("c",500,(val1,val2)-> val1+val2));



    }
}
