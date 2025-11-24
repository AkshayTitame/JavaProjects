package com.pass_by_value;

public class Practice1 {
    public static void main(String[] args) {
        String course = new String("Java");
        displayData(course);
        System.out.println(course);
    }
    public static void displayData(String course){
        course = "Technology";
    }

}
