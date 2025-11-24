package com.car_booking_system;

public record Customer(int custId,String customerName,String pickupLocation, String dropLocation, int distance, String phone)
{
    public Customer
    {
        if(custId<=0)
        {
            System.out.println("id must be positive Integer Number");
            System.exit(0);
        }
        else if (customerName==null|customerName.isEmpty())
        {
            System.out.println("Please Enter the name");
        }
        else if (pickupLocation==null|pickupLocation.isEmpty())
        {
            System.out.println("please Enter the Pick Up Location");
        }
        else if (dropLocation == null| pickupLocation.isEmpty())
        {
            System.out.println("Please Enter the Pick up Location");
        }
        else if (distance<=0)
        {
            System.out.println("wrong input");
        }
        else if (phone == null || phone.isEmpty()|| phone.length()>10)
        {
            System.out.println("Validation Error: Phone number must be 10 digits only.");
            System.exit(0);
        }
    }

}
