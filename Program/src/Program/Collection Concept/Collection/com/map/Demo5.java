package com.map;

import java.util.HashMap;
import java.util.Map;

public class Demo5
{
    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();

        map.computeIfAbsent("A",key->key.length());
        map.computeIfAbsent("B",key -> 100);
        map.computeIfAbsent("B",key -> 200);
        map.computeIfPresent("B",(val1,val2)-> val2+10);
        map.merge("B",500, (val1 ,val2)-> val1+val2);

        map.forEach((key,val)->System.out.println(key+" : "+val));

        for(Map.Entry<String, Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }
    }
}
