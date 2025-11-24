package com.car_booking_system;


public class CabCustomerServiceTester
{
    public static void main(String[] args)
    {

       Customer c = new Customer(1,"john","Ameerpet","Sikandrabad",3,"1111111111");

        CustomerService cs = new CustomerService();
       cs.addCustomer(new Customer(1,"john","Ameerpet","Sikandrabad",3,"1111111111"));
       cs.addCustomer(new Customer(2,"smith","Ameerpet","Sikandrabad",5,"2222222222"));


       double john = cs.calculateBill(new Customer(1,"john","Ameerpet","Sikandrabad",3,"11111111111"));
        System.out.println("Your bill is "+john);
        double smith = cs.calculateBill(new Customer(-2,"smith","Ameerpet","Sikandrabad",6,"2222222222"));
        System.out.println("Smith please pay Your bill of Rs "+smith);

    }
}
