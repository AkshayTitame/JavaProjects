package com.exception_handling;

import java.util.Scanner;

public class UncheckedExceptionAgeVoter extends RuntimeException
{
    public static void main(String[] args) {
        System.out.println("Enter the age ");
        Scanner sc = new Scanner(System.in);

            int age = sc.nextInt();
            if(age>=18){
                System.out.println("Your Are Eligible for the Voting ");
            }
            else{
                try{
                    throw new UncheckedExceptionAgeVoter();
                }
                catch (UncheckedExceptionAgeVoter e){
                    System.out.println("Your are not the eligible for the Voting");
                }

            }



    }
}
