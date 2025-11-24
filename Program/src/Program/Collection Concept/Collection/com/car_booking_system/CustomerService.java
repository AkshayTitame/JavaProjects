package com.car_booking_system;

import java.util.ArrayList;

public class CustomerService
{
    private ArrayList<Customer> customers;


    public CustomerService()
    {
        this.customers = new ArrayList<>();  // composition
    }

    public void addCustomer(Customer customer)
    {
       customers.add(customer);
    }

    private boolean isFirstCustomer(Customer customer)
    {
        for (Customer customer1: customers)
        {
                if(customer1.phone()==customer.phone())
                {
                    return false;
                }
        }
        return true;
    }

    public double calculateBill(Customer customer)
    {
         if (!isFirstCustomer(customer))
        {
            if(customer.distance()<4)
            {
                    return 80;
            } else if (customer.distance()>4)
            {
                return 80+(customer.distance()*customer.distance());
            }

            
        }
         return 0.0;


    }





}
