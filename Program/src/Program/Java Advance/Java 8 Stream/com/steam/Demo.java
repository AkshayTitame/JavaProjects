package com.steam;

import java.util.ArrayList;
import java.util.stream.Stream;

public class Demo
{
    public static void main(String[] args)
    {
        ArrayList<String> listOfCityes = new ArrayList<>();
        listOfCityes.add("Hyderabad");
        listOfCityes.add("Indore");
        listOfCityes.add("Pune");
        listOfCityes.add("Kolkata");
        listOfCityes.add("Haryana");

        // converting the collection into Stream

        Stream<String> cities = listOfCityes.stream();

        cities.forEach(System.out::println);

    }
}
