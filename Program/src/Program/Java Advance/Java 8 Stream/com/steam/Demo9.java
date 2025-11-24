package com.steam;

import java.util.List;

import java.util.stream.Stream;

record Employee (Integer id, String name, Double salary){

}
public class Demo9 {
    public static void main(String[] args) {
        Employee e1 = new Employee(1,"Akshay",90000D);
        Employee e2 = new Employee(2, "Arayn", 40000D);
        Employee e3 = new Employee(2, "Arayn", 60000D);
        Employee e4 = new Employee(2, "Arayn", 71000D);
        Employee e5 = new Employee(2, "Arayn", 45000D);
        Employee e6 = new Employee(2, "Arayn", 92000D);
        Employee e7 = new Employee(2, "Arayn", 25000D);

        List<Employee> fiteredEmployee = Stream.of(e1,e2,e3,e4,e5,e6,e7)
                .filter(emp -> emp.salary()>500000)
                .toList();
        fiteredEmployee.forEach(System.out::println);


    }
}
