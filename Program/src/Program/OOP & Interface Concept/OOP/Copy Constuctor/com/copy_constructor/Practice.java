package com.copy_constructor;
class Employee{
    private int empId;
    private String empName;
    public Employee(int empId, String empName)
    {
        this.empId = empId;
        this.empName = empName;
    }

    public int getEmpId(){
        return empId;
    }
    public String getEmpName(){
        return empName;

    }

}
class Manager{
    private int magId;
    private String magName;
    public Manager(Employee employee)
    {   super();
        this.magId = employee.getEmpId();
        this.magName = employee.getEmpName();
    }

    public String toString()
    {
        return "Manager ID = "+magId+" Manager Name = "+magName;
    }
}

class Main {
    public static void main(String[] args) {
        Employee e = new Employee(1,"Akshay");

        Manager m = new Manager(e);
        System.out.println(m);

    }
}