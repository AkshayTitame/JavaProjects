package com.steam;

import java.util.Arrays;
import java.util.List;

public class Demo15
{
    public static void main(String[] args) {
        List<Integer> listOfNumbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,112);
         List<Integer> list = listOfNumbers.stream().map(num ->num+10).toList();

        System.out.println(list);

    }


}
