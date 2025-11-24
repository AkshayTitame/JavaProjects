package com.aggrigation;

public class Student {
    private int id;
    private String name;
    private String address;
    private College college;

    public Student(int id, String name, String address, College college){
        this.id = id;
        this.name = name;
        this.address = address;
        this.college = college;
    }

    public String toString(){
        return "Student Id is: "+id+"\nStudent Name is: "+name+"\nStudent address Is: "+address+college;
    }
}
