package com.constructor;

class Alpha1{
    public Alpha1()
    {
        System.out.println("Super class constructor");
    }
}
class Beta1 extends Alpha{
                                                                // Here java compiler class the default no argument constructor of the super class
}
class Gamma extends Beta1{
    public Gamma()
    {                                                           // Here java compiler class the default no argument constructor of the super class
                System.out.println("Gamma class Constructor");
    }
}
public class Practice1 {
    public static void main(String[] args) {
        new Gamma();
    }
}
