package com.student_management_system_map;

import java.sql.SQLOutput;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class StudentDataManagement
{
    public static void main(String[] args) {
        HashMap<String,Integer> hs = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("---------- Student Management Menu -------------");

        while (true) {
            System.out.println("1) Add Student :\n" +
                    "2) Update Marks : \n" +
                    "3) Delete Student : \n" +
                    "4) Search Student : \n" +
                    "5) Display All Students : \n" +
                    "6) Show Topper : \n" +
                    "7) show Lowest Scorer : \n" +
                    "8) Show Total and Average Marks : \n" +
                    "9) Exit : ");

            System.out.print("Enter Choice : ");
            int choice = Integer.parseInt(sc.nextLine());


            switch (choice){
                case 1:
                    System.out.println("Enter Your Name : ");
                    String name = sc.nextLine();
                    System.out.println("Enter Your Marks : ");
                    Integer marks = Integer.parseInt(sc.nextLine());

                    if(hs.putIfAbsent(name,marks)!=null)
                    {
                        System.out.println("this entry is already there ");
                    }
                    else{
                        System.out.println("Student Added Successfully");
                    }

                    break;

//                    hs.forEach((name1,marks1)-> System.out.println(name1.));
                case 2:
                    System.out.print("Enter Student Name to Update the Marks : ");
                     name = sc.nextLine().toLowerCase();
                    System.out.println("Enter the Marks : ");
                    marks = Integer.parseInt(sc.nextLine());
                    if(hs.containsKey(name))
                    {
                        System.out.println(hs.put(name,marks));
                    }
                    else System.out.println("Student is not Available");
                    break;

                case 3:
                    System.out.print("Enter Student name to delete : ");
                    name = sc.nextLine();
                    if(hs.containsKey(name)){
                        hs.remove(name);
                    }
                    else System.out.println("Student is not Available");
                    break;

                case 4:
                    System.out.println("Enter Student Name to Search : ");
                    name = sc.nextLine();
                    if(hs.containsKey(name))
                    {
                        System.out.println(name+" : "+hs.get(name));
                    }
                    else System.out.println("");
                    break;

                case 5:
                    System.out.println(hs);

                    break;

                case 6:

//                    Collections.max();
                case 7:
                    System.out.println(hs);
            }
        }





    }
}
