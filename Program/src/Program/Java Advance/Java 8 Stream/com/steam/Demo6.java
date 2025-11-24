package com.steam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Demo6
{
    public static void main(String[] args)
    {
        Stream<Integer> streamNumber = Stream.of(10,20,30,40,50); // it is use for the create a stream from a set of elements or from an array
        streamNumber.forEach(System.out::println);

        System.out.println(".............................................................");

        int nu [] = {4,1,2,4,7,9,5};

        List<Integer> listOfNumber = Arrays.asList(1,2,3,4,5,6,7,8,9);

        listOfNumber.stream()
                .filter(num -> num%2==1)
                .forEach(System.out::println);


        System.out.println("............................................................");

        List<Integer> listOfNumber1 = new ArrayList<>();

        for(Integer num : listOfNumber){
            if(num%2==0){
                listOfNumber1.add(num);
            }
        }
        listOfNumber1.forEach(System.out::println);
    }
}
