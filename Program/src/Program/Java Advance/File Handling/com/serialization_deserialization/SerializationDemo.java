package com.serialization_deserialization;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class SerializationDemo
{
    public static void main(String[] args) throws IOException
    {
        File folder = new File("D:\\new");
        folder.mkdirs();
        var fout = new FileOutputStream("D:\\new\\Employee.txt");
        var oos = new ObjectOutputStream(fout);
        var sc = new Scanner(System.in);

        System.out.println("Enter the how many student to store : ");
        int studentNo = Integer.parseInt(sc.nextLine());

        ArrayList<Student> listOfStudent = new ArrayList<>(studentNo);

        for(int i = 1; i<studentNo;i++)
        {
            listOfStudent.add(Student.getStudentObject());
        }

        try(fout;sc)
        {
            int noOfObject = Integer.parseInt(sc.nextLine());
            for (int i =0;i<=noOfObject;i++)
            {
                Employee employee =Employee.getEmployeeObject();
                oos.writeObject(employee);
            }
            System.out.println("Employee Data Stored.......");
        }
        catch (Exception e){
            System.out.println("Exception Encounter : "+e);
        }

    }
}
