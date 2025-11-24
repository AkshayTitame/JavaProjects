package com.steam;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Demo8
{
    public static void main(String[] args)
    {
        List<String> listOfName = List.of("Aryan","Aniket","Raj","Rohit","Aryan","Ajinkya","Ankit");

        System.out.println(listOfName);

        System.out.println(".............................................................");

        Set<String> filteredName = listOfName.stream()
                .filter(str ->str.startsWith("A"))
                .collect(Collectors.toSet());
        System.out.println(filteredName);

        System.out.println("..............................................................");

        listOfName.stream()
                .filter(str -> str.startsWith("R"))
                .forEach(System.out::println);
    }
}
