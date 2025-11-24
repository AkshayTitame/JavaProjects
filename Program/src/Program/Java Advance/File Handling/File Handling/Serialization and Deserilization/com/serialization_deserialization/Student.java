package com.serialization_deserialization;


import java.io.Serializable;
import java.time.LocalDate;
import java.util.Scanner;

public class Student implements Serializable
{
    private Integer studentId;
    private String studentName;
    private Double studentFees;
    private LocalDate dateOfAdmission;

    public Student(Integer studentId, String studentName, Double studentFees, LocalDate dateOfAdmission)
    {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentFees = studentFees;
        this.dateOfAdmission = dateOfAdmission;
    }

    public static Student getStudentObject()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the id : ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.println("Enter the Student Name : ");
        String name = sc.nextLine();
        System.out.println("Enter the Student Fees");
        double fees = Double.parseDouble(sc.nextLine());

        LocalDate ld = LocalDate.now();

        return new Student(id,name, fees,ld);


    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", studentFees=" + studentFees +
                ", dateOfAdmission=" + dateOfAdmission +
                '}';
    }
}
