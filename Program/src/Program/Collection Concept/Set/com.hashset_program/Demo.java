package com.hashset_program;

import java.util.*;

public class Demo
{
    public static void main(String[] args)
    {
        Boolean values[] = new Boolean[8];
        HashSet<String> hs = new HashSet<>();
        values[0]= hs.add("Ravi");
        values[1]= hs.add("Akshay");
        values[2]= hs.add("Rushi");
        values[3]= hs.add("Rushi");
        values[4]= hs.add("Kunal");
        values[5]= hs.add("Balu");
        values[6]= hs.add(null);
        values[7]= hs.add(null);

        hs.forEach(str->System.out.println(str));

        System.out.println(Arrays.toString(values));




    }
}
