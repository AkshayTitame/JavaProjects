package com.exception_handling;

import java.util.Scanner;

class CarStoppedException extends Exception{
    public CarStoppedException ()
    {

    }

    public CarStoppedException(String str)
    {
             super(str);
    }

}
class CarPunctureException extends Exception{
    public CarPunctureException()
    {

    }
    public CarPunctureException(String str)
    {
        super(str);
    }
}
class CarHeatException extends Exception{
    public CarHeatException()
    {

    }
    public CarHeatException(String str)
    {
        super(str);
    }
}

class CarTest{
    public static void stop(String str)
    {
        try {
            if(str.equalsIgnoreCase("stop"))
            throw new CarStoppedException();
            else
                System.out.println("Car not stall.");
        }
        catch (CarStoppedException e){
            System.err.println("please Stop 1 min Signal is There");


        }
    }
    public static void puncture(String str)
    {
        try {
            if(str.equalsIgnoreCase("yes"))
            throw new CarPunctureException(str);
            else
            System.out.println("Car not stall.");
        }
        catch (CarPunctureException e){
            System.err.println("please wait 20 min ");
        }
    }public static void carHeat(String str)
    {
        try {
            if(str.equalsIgnoreCase("Yes"))
            throw new CarHeatException(str);
            else
                System.out.println("Car not stall.");
        }
        catch (CarHeatException e){
            System.err.println("Car is heated more than 50 degrees Celsius.");
        }
    }
}

public class CarUser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("What is Problem \t\t \n1) Stop \t\t \n2) Move  \t\t\n3) go    \t\t\n4) Car is Puncture  \t\t\n5) car is Heat  ");
        System.out.println("Enter Your Choice");
        int choice = sc.nextInt();
        switch (choice){
                case 1:
                CarTest.stop("Stop");
                break;
                case 2:
                CarTest.stop("move");
                break;
                case 3:
                CarTest.stop("go");
                break;
                case 4:
                CarTest.puncture("yes");
                break;
                case 5:
                CarTest.carHeat("yes");
                break;

        }
    }
}
