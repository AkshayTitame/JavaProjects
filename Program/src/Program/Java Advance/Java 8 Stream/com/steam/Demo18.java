package com.steam;

import java.util.Arrays;
import java.util.List;

public class Demo18
{
    public static void main(String[] args)
    {

        System.out.println("For Using the Collection taking the First Charter of the String of Name");
        List<String> listOfName = Arrays.asList("Akshay","Rushikesh","Sopan","Kartik","Krushna","Kunal","Ravi");

        List<Character> firstCharacter = listOfName.stream()
                .map(name -> name.charAt(0))
                .toList();

        firstCharacter.forEach(System.out::println);

        System.out.println("........................................................................................................");

        System.out.println("For Using the Arrays to taking the First character of the String of the Name");
        String []listOFNameUsingArrays =  {"Akshay","Rushikesh","Sopan","Kartik","Krushna","Kunal","Ravi"};

                        Arrays.stream(listOFNameUsingArrays)
                                .map(name -> name.charAt(0))
                                .forEach(System.out::println);


    }
}
