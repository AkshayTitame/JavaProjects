package com.demo;

import java.util.Scanner;

public class Palindrome
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine();

        int num = str.length();
        int lenght1 = num;
       int rev=0;
       while (num!=0)
       {
        int r = num %10;
        rev = rev*10+r;
        num = num /10;

       }
       if(lenght1==rev){
           System.out.println(str +" is Palindrome");
       }
       else {
           System.out.println(str+" Not a Palindrome");
       }
    }
}
