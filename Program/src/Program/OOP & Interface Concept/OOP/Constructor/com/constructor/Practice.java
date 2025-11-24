package com.constructor;
class Alpha{
    public Alpha()
    {
        System.out.println("Super class constructor");
    }
}
class Beta extends Alpha{
    public Beta()
    {
        System.out.println("Sub class constructor");
    }
}
public class Practice {
    public static void main(String[] args) {
        new Beta();
    }
}
