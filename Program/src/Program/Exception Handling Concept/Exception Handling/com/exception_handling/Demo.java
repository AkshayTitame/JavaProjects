package com.exception_handling;

class Alpha{
    static
    {
        System.out.println("Demo static block");
    }
}

public class Demo {

    public static void main(String[] args)
    {
        System.out.println("Main method Start");
        m1();
        System.out.println("Main method End");
    }

    public static void m1() {
        System.out.println("m1 Method Start");
        try {
            m2();
        }
        catch (ArithmeticException e){
            System.out.println("Please enter the Number");
        }
        System.out.println("m1 Method ended");
    }

    public static void m2()
    {
        System.out.println("m2 Method Start");
        try {

            Class.forName("com.exception_handling.Alpha");
        }
        catch (ClassNotFoundException e){
            System.out.println("Class Not Found");
        }
        System.out.println("M2 Method End");
    }


}
