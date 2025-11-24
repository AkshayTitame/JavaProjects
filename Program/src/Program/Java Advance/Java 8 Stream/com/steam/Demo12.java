package com.steam;

import java.util.Arrays;
import java.util.List;

public class Demo12
{
    public static void main(String[] args)
    {

        List<String> fruits = Arrays.asList("Apple","Banana","Cherry");

        System.out.println(fruits);

        fruits.stream()
                .filter(fruit ->  fruit.startsWith("A"))
                            .forEach(System.out::println);

    }
}
