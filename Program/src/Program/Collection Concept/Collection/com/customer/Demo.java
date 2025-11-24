package com.customer;

import java.util.ArrayList;
import java.util.Collections;

public class Demo
{
    public static void main(String[] args)
    {
        ArrayList<Customer> listOfCustomer = new ArrayList<>();
        listOfCustomer.add(new Customer(5,"Scott",25D));
        listOfCustomer.add(new Customer(2,"Martin",12D));
        listOfCustomer.add(new Customer(1,"Amit",7D));
        listOfCustomer.add(new Customer(15,"Tejas",45D));
        listOfCustomer.add(new Customer(7,"Akshay",32D));

        System.out.println("Sorting the Arrays base on the Number : ");
        Collections.sort(listOfCustomer,(o1,o2)->o1.getCustomerNumber()-o2.getCustomerNumber());
        listOfCustomer.forEach(System.out::println);


        System.out.println("Sorting the Arrays base on the Name : ");
        Collections.sort(listOfCustomer,(o1,o2)->o1.getCustomerName().compareTo(o2.getCustomerName()));
        listOfCustomer.forEach(System.out::println);

        System.out.println("Sorting the Arrays base on the Bill : ");
        Collections.sort(listOfCustomer,(o1,o2)->o1.getCustomerBill().compareTo(o2.getCustomerBill()));
        listOfCustomer.forEach(System.out::println);



    }
}
