package com.Stack;
import java.util.List;

import java.util.Stack;

public class Demo
{
    public static void main(String[] args)
    {
        Stack<Integer> s = new Stack<>();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);

        s.forEach(System.out::println);

        System.out.println("After the Pop Opration is Perform : ");

        System.out.println(s.pop());
        s.forEach(System.out::println);

        System.out.println(s.empty());

        System.out.println("After Adding the Element ");
        s.add(10);
        s.forEach(System.out::println);

        List l = null;





    }
}
