package com.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Demo3
{
    public static void main(String[] args) {
        Map<String, List<String>> studentSubject = new HashMap<>();

        studentSubject.computeIfAbsent("Scott",key -> new ArrayList<String>()).add("Phy");

        studentSubject.computeIfAbsent("Scott",kay ->new ArrayList<>()).add("Chem");



        studentSubject.forEach((key,val)-> System.out.println(key+""+val));

        studentSubject.computeIfPresent("Scott",(key,value)->
        {
            value.add("Math");
            return value;
        }
        );


        System.out.println(studentSubject.size());
        System.out.println(studentSubject);



    }
}
