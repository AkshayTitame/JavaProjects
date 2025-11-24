package com.exception_handling;
import java.util.InputMismatchException;
import java.util.Scanner;


class InvalidAgeException  extends Exception
{
    int age ;
    public InvalidAgeException(int age)
    {
        this.age = age;
    }
    public void ageCheckSystem(){
        if(age>=18){
            System.out.println("You are drive the Car");
        }
        else {
            try {
                throw new InvalidAgeException(age);

            } catch (InvalidAgeException e) {
                System.out.println("Your are not eligible for the driving the car Your age not fill the Criteria Your age is "+age);

            }

        }
    }
}

public class AgeCheckDrivingSystem {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number");
        try(sc)
        {
            int age = sc.nextInt();
            if(age <0){
                System.out.println("Your age is Negative " +age);
            }
            InvalidAgeException a = new InvalidAgeException(age);
            a.ageCheckSystem();
        }
        catch (InputMismatchException e)
        {
            System.out.println("Your are not enter the Proper Ans");
        }



    }
}
