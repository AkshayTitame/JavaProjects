package com.association;

import java.util.Scanner;

public class Trainer {

    public static void viewStudentProfile(Student student){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Id : ");
        int id = Integer.parseInt(sc.nextLine());

        if(id == student.getId()){
            System.out.println("The Student id is : "+student.getId()+" Name is : "+student.getName()+" and Marks is: "+student.getMark());
        }
        else {
            System.out.println("Sorry Id not Match");
        }
    }
}
