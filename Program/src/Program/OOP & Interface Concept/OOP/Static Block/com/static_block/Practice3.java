package com.static_block;



class Employee{
    static{
        id =10;                                  // Static variable before declaration it will initialization is possible
//        System.out.println(x);                // static keyword before declaration is not the call it will generate the error
        System.out.println(Employee.id);
    }
    static int id;
}
public class Practice3 {
    public static void main(String[] args) {

    }
}
