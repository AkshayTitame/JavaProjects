package com.constructor_chaining_3_approach;
class Employee{
    public double salary;

    public Employee(double salary){
        this.salary = salary;
    }
}
class Developer extends Employee{
    public Developer(double salary){
        super(salary);                          // the Sub Class Constructor call Super class Constructor form the Sub Class This is Constructor Chaining
    }
    public String toString(){
        return "The Developer Salary is : "+salary;
    }
}
class Designer extends Employee{
    public Designer(double salary){
        super(salary);
    }
    public String toString(){
        return "The Designer Salary is : "+salary;
    }
}
public class Practice {
    public static void main(String[] args) {


        Developer d = new Developer(25000);
        System.out.println(d);
        Designer des = new Designer(20000);
        System.out.println(des);
    }
}
