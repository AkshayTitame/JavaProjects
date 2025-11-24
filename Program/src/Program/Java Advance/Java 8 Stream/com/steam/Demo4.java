package com.steam;

import java.util.stream.Stream;

public class Demo4
{
    public static void main(String[] args)
    {
//        Stream<Double> stream = Stream.generate(()->Math.random()); // [0.0 to 0.9]
//        stream.forEach(System.out::println);

        Stream<Double> stream1 = Stream.iterate(51.0, n->n+1);
        stream1.limit(10).forEach(System.out::println);



    }
}
