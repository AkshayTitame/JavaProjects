package com.steam;

import java.util.Arrays;

public class Demo14
{
    public static void main(String[] args) {

        int [] number = {2,3,4,5,6,7,8,9,10,71,21,22,42};


        int [] primeNumbers = Arrays.stream(number)
                .filter(num -> Demo14.isPrime(num))
                .toArray();

        System.out.println(Arrays.toString(primeNumbers));


    }
    public static boolean isPrime(int num){
        if(num<2){
            return false;
        }
        for(int i =2; i<Math.sqrt(num); i++){
            if(num%i==0){ return false;}
        }
        return true;
    }
}
