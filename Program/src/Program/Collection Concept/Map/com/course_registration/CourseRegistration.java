package com.course_registration;

import java.util.*;

public class CourseRegistration
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        HashMap<String, List<String>> hs = new HashMap<>();
        while (true)
        {
        System.out.println("------ Course Registration Menu -------");

        System.out.println("1) Register Student to Course :" +
                "\n2) Remove Student From Course : " +
                "\n3) View Course-Wise Student List : " +
                "\n4) Exit ");

        System.out.println("Enter Your Choice : ");
        int choice = Integer.parseInt(sc.nextLine());

        String courseName;
        String studentName;

    switch (choice)
    {

        case 1:
            System.out.println("Enter the Course Name : ");
            courseName = sc.nextLine();
            System.out.println("Enter the Student Name : ");
            studentName = sc.nextLine();

            hs.computeIfAbsent(courseName, key -> new ArrayList<>()).add(studentName);
            break;


        case 2:
            System.out.println("Enter Course Name to remove : ");
            courseName = sc.nextLine();
            System.out.println("Enter the Student Name to remove : ");
            studentName = sc.nextLine();

            hs.computeIfPresent(courseName, (key, val) -> val).remove(studentName);
            break;

        case 3:

            hs.forEach((k, v) -> System.out.println(k + " -> " + v));
            break;

        case 4:
            System.exit(0);

    }
}


    }
}
