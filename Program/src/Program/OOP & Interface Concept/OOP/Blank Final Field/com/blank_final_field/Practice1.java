package com.blank_final_field;


class Demo1{
    final String name;
    public Demo1(){
        name = "Akshay";
    }
    public Demo1(String name){
        this.name = name;
    }
    public String toString(){
        return "The Value of Name = "+name;
    }
}
public class Practice1 {
    public static void main(String[] args) {
        Demo1 d = new Demo1();
        System.out.println(d);
        Demo1 d1 = new Demo1("Rushi");
        System.out.println(d1);
    }
}
