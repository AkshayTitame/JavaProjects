package com.steam;

import java.util.Arrays;
import java.util.List;

public class Demo5
{
    public static void main(String[] args)
    {
        List<Integer> listOfNumbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        // Add a constant Value 10 to all the Numbers

        List<Integer> list = listOfNumbers.stream().map(num -> num+10).toList();
        System.out.println(list);

        System.out.println("......................................");

        List<Integer> immutableList = List.of(1,2,3,4,5,6,7,8,9,10);

        // fetch all the Unique even Numbers and find the cube of those Numbers

        immutableList.stream()
                .distinct()
                    .filter(num -> num%2==0)
                         .map(n -> n*n*n)
                            .forEach(System.out::println);


    }
}
