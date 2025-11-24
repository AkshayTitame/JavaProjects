package com.map;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class Demo4
{
    public static void main(String[] args) {

        Map<String,Integer> flights = new HashMap<>();

        flights.put("Mumbai",2500);
        flights.put("Mumbai",5000);
        flights.put("Pune",5200);
        flights.put("Nashik",5000);

        int min = Collections.min(flights.values());

        for(Map.Entry<String,Integer> entry : flights.entrySet())
        {
            if(entry.getValue() == min)
            {
                System.out.println("Low cost flights is : "+entry.getKey()+" Price is : "+entry.getValue());
            }

        }



    }
}
