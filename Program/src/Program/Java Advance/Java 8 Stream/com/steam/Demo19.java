package com.steam;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo19
{
    public static void main(String[] args) {
        List<String> indianPlayer = Arrays.asList("Rohit","Virat","Dhoni","Akshay","Gill","Ravi");
        List<String> engPlayer = Arrays.asList("Stoke","Root","Brook","Butler");

        List<List<String>> ipl = Arrays.asList(indianPlayer,engPlayer);

        System.out.println(ipl);

        System.out.println("..............................................................................");

        List<String> flatteningColl = ipl.stream()
                .flatMap(team ->team.stream())
                .collect(Collectors.toList());

        flatteningColl.forEach(System.out::println);


    }
}
