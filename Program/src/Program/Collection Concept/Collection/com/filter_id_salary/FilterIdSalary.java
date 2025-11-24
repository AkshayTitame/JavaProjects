package com.filter_id_salary;

import java.util.ArrayList;

import java.util.Collections;

record Employee(Integer id, String name, Double salary){

}

public class FilterIdSalary {
    public static void main(String[] args)
    {

        ArrayList<Employee> arrayList = new ArrayList<>();
        arrayList.add(new Employee(101,"Scott",45000D));
        arrayList.add(new Employee(132,"alean",50000D));
        arrayList.add(new Employee(121,"virat",52200D));
        arrayList.add(new Employee(107,"swapnil",21000D));
        arrayList.add(new Employee(102,"Rushi",65000D));

        System.out.println("Before the Data sorting : ");
        arrayList.forEach(System.out::println);

        System.out.println("After the Sorting the id : ");
        Collections.sort(arrayList,(p1,p2)-> p1.id().compareTo(p2.id()));
        arrayList.forEach(System.out::println);

        System.out.println("After the Sorting the Salary");
        for(Employee e : arrayList)
        {
            if(e.salary()>=50000D){
                System.out.println(e);
            }
        }
    }
}
