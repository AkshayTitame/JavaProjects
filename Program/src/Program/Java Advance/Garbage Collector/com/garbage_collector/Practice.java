package com.garbage_collector;

class Employee{
    public int id;
    public String name;
    public Employee(int id, String name){

        this.id = id;
        this.name = name;
    }
    public String toString(){
        return "Id "+id+" Name "+name;
    }
}

public class Practice {
    public static void main(String[] args) {
        Employee e = new Employee(1,"Akshay");
        System.out.println("Before the using Gc ");
        System.out.println(e);
        e = null;
        System.out.println("After Using Gc ");
        System.out.println(e);
    }
}
