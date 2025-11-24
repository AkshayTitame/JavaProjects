package com.constructor;
class Demo
{
    Demo(){
        System.out.println("Demo class no Argument Constructor ");
    }
    Demo(String name)
    {
        System.out.println("Super class Constructor "+name);
    }
}
class Test extends Demo{
    Test()
    {
        super("Akshay");                               // if we are are calling the explicitly super class constructor so java complier only class the you class the constructor of the super class
                                                                // the above program no argument constructor is not call because you are calling the parameterize constructor
                                                                // if we are not write the any super() that time compiler automatically call the deflate constructor or non parametrize constructor
        System.out.println("Super class Constructor ");
    }
}
public class Practice2
{
    public static void main(String[] args) {
        new Test();
    }
}
