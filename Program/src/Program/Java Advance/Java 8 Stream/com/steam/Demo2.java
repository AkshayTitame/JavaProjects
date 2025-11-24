package com.steam;

import java.util.Arrays;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class Demo2
{
    public static void main(String[] args) {
        int x[] = {10,20,30,40};
        IntStream stream = Arrays.stream(x);
        stream.forEach(System.out::println);

        long x1[] = {10L,20L,30L,40L};
        LongStream stream1 = Arrays.stream(x1);
        stream1.forEach(System.out::println);

        double x2[] = {10D,20D,30D,40D};
        DoubleStream stream2 = Arrays.stream(x2);
        stream2.forEach(System.out::println);

        String x5[] = {"Pune","Indore","Mumbai"};
        Stream<String> stream5 = Arrays.stream(x5);
        stream5.forEach(System.out::println);

        Stream<Integer> stream7 = Stream.of(1,2,3,4,5,6,7);
        stream7.forEach(System.out::println);


    }
}
