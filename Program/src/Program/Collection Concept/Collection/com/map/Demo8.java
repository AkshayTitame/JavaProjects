package com.map;


import java.util.Map;
import java.util.TreeMap;

record Product(Integer id, String name, double v)
{



}
public class Demo8
{
    public static void main(String[] args)
    {
        TreeMap<Product, String> map = new TreeMap<>((p1,p2)-> p1.name().compareTo(p2.name()));
        map.put(new Product(5, "Mobile", 500D),"Hyderabad");
        map.put(new Product(1,"Laptop", 500D),"Pune");
        map.put(new Product(7,"Tab", 500D),"Mumbai");
        map.put(new Product(2,"LCD", 500D),"Nashik");
        System.out.println(map);

        map.forEach((key,val) -> System.out.println(key+" : "+val));

        for(Map.Entry m : map.entrySet())
        {
            System.out.println(m.getKey()+" : "+m.getValue());
        }

    }
}
