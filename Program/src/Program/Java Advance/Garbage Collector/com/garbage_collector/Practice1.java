package com.garbage_collector;

class Student{
    public int id;
    public String name;
    public Student(int id, String name){

        this.id = id;
        this.name = name;
    }
    public String toString(){
        return "Id "+id+" Name "+name;
    }
}

public class Practice1 {
    public static void main(String[] args) {
       Student s = new Student(1,"Akshay");  // First Object is delete for the Garabge Collector Because the this referance Variable refer by the Other Object
        System.out.println("Before the using Gc ");
        s = new Student(2,"Rushi");
        System.out.println(s);
        System.out.println("After Using Gc ");
        System.out.println(s);
    }
}
