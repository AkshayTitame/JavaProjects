package com.student_enrollment_process;

import java.util.Scanner;


public class StudentEnrollmentProcess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Course []courses = new Course[3];
        courses[0] = new Course(1,"Java",35000D);
        courses[1] = new Course(2,".net",30000D);
        courses[2] = new Course(3,"Python",32000D);




        Offer []offer = new Offer[2];
        offer[0] = new Offer("Special discount : Get 20% off on all courses!");
        offer[1] = new Offer("Limited time offer: Enroll in any two courses and get one course free!");

        EducationInstitute eduIn = new EducationInstitute
                (courses,offer);

        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();

        Student student = new Student(name,eduIn);
        student.viewCoursesAndFess();
        student.viewOffers();

        System.out.print("Enter the Course Id : ");
        int id = sc.nextInt();
        student.enrollIncourse(id);
        sc.close();

    }
}
