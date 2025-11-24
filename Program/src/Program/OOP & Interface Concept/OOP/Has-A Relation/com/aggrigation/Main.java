package com.aggrigation;

public class Main {
    public static void main(String[] args) {
        College college = new College("Sandip University","Nashik");
        Student student = new Student(1,"Akshay","Nimbral",college);
        System.out.println(student);
    }
}
