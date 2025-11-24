package com.steam;

import java.util.Arrays;

public class Demo10
{
    public static void main(String[] args)
    {
        String []names = {"Akshay","Raj","Riya","Smith","Sachin"};

        Object[] array = Arrays.stream(names)
                .filter(name ->name.length()>4)
                .toArray();

        System.out.println(Arrays.toString(array));


    }
}
