package com.serialization_deserialization;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Scanner;

public class Employee implements Serializable
{
    private int id;
    private String name;
    private double salary;
    private LocalDate hireDate;

    public Employee(int id, String name, double salary, LocalDate hireDate)
    {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public static Employee getEmployeeObject()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Employee Id :");
        int id = Integer.parseInt(sc.nextLine());
        System.out.println("Enter the Employee Name :");
        String name= sc.nextLine();
        System.out.println("Enter the Employee Salary :");
        double salary = Double.parseDouble(sc.nextLine());

        LocalDate ld = LocalDate.now();

        return new Employee(id,name, salary,ld);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", hireDate=" + hireDate +
                '}';
    }
}
