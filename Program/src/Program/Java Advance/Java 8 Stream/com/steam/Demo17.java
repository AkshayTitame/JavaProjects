package com.steam;

import java.util.ArrayList;
import java.util.List;

record Student (Integer id,String name, Double fee){}
public class Demo17 {
    public static void main(String[] args) {

        ArrayList<Student> listOfStudent = new ArrayList<>();
        listOfStudent.add(new Student(1,"Akshay",5000D));
        listOfStudent.add(new Student(1,"Akshay",4500D));
        listOfStudent.add(new Student(1,"Akshay",1110D));
        listOfStudent.add(new Student(1,"Akshay",8500D));
        listOfStudent.add(new Student(1,"Akshay",2100D));
        listOfStudent.add(new Student(1,"Akshay",3500D));

        System.out.println("Original Student Data with Base Fees Is: ");
        listOfStudent.forEach(System.out::println);

        //add 500D in the fee for the all fees

       List<Double> afterIncrementFee = listOfStudent.stream()
                .map(num -> num.fee()+500D)
                .toList();

       afterIncrementFee.forEach(System.out::println);

    }
}
