package com.steam;

import java.util.Arrays;

public class Demo11
{
    public static void main(String[] args)
    {
        int[] numbers = {2,3,4,5,6,7,8,9,10,11,12,13,14,15};

        int[] primeNumbers = Arrays.stream(numbers)
                .filter(num -> Demo11.isPrime(num))
                .toArray();

        System.out.println("Prime numbers is : "+Arrays.toString(primeNumbers));

    }
    // Method to check if a number is prime or not

    private static boolean isPrime(int num)
    {
        if(num<2)
        {
            return false;
        }
        for(int i = 2; i<num; i++){
            if(num %2 ==0)
            {
                return false;
            }
        }
        return true;

    }
}
