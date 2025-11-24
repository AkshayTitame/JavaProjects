package com.customer_comparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class CustomerComparator
{
    public static void main(String[] args) {


                Scanner sc = new Scanner(System.in);
                System.out.print("Enter the Size of Arrays : ");
                int size = Integer.parseInt(sc.nextLine());
               Customer[] customers = new Customer[size];

//            int element = 1;
                for (int i = 0;i<size;i++){
                    System.out.println("Enter the Element : "+i);
                    System.out.print("Enter the id : ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter the Name : ");
                    String name = sc.nextLine();
                    System.out.print("Enter the Bill : ");
                    Double bill = Double.parseDouble(sc.nextLine());

                    customers[i]= new Customer(id,name,bill);

                }

        System.out.println("Sorting the Array By using the Customer Id ");

        Comparator<Customer> compId = (c1,c2) ->c1.id().compareTo(c2.id());

            Arrays.sort(customers,compId);
            for(Customer customer : customers)
            {
                System.out.println(customer);
            }


        System.err.println("Soring the Array By using the Customer Name");
            Comparator<Customer> cmpName = (c1,c2) ->

                    c1.name().compareTo(c2.name());
        Arrays.sort(customers,cmpName);
       for(Customer cus : customers){
           System.out.println(cus);
       }

       Comparator<Customer> comid = new Comparator<Customer>() {
           @Override
           public int compare(Customer o1, Customer o2) {
               return 0;
           }
       };

        System.err.println("Sorting the Array using the Bill : ");

       Arrays.sort(customers,(c1,c2)-> Double.compare(c1.bill(),c2.bill()));


       for(Customer con : customers){
           System.out.println(con);
       }



    }


}



