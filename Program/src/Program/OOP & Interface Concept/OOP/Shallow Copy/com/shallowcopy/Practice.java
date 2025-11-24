package com.shallowcopy;

class Employee{
    private int id;
    private String name;

    public Employee(int id, String name){
        this.id = id;
        this.name = name;
    }
    public String toString(){
        return "id = "+id+" Name = "+name;
    }

    public void setId(int id){
        this.id = id;
    }

    public int getId(){
        return this.id;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

}
class Practice {
    public static void main(String[] args) {

        Employee e = new Employee(1,"Akshay");

        System.out.println("Before Modification ");
        System.out.println(e);
        Employee e1 = e;
        System.out.println("After Modification = ");

        e1.setId(5);
        e1.setName("Rushi");

        System.out.println(e);
        System.out.println(e1);




        // Employee e1 = e;
        // System.out.println("After Modification ");
        // e1.setId(5);
        // e1.setName("Ravi");
        // System.out.println(e1);
        // System.out.println(e);
    }
}
