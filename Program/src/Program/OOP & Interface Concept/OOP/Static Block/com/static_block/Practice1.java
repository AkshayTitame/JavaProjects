package com.static_block;
class Demo{
    static int id;
    static {
        id =101;
        System.out.println("1 Static block");
    }
    static {
        id =200;
        System.out.println("1 Static block");
    }
    static {
        id =300;
        System.out.println("1 Static block");
    }
}
public class Practice1 {
    public static void main(String[] args) {

        System.out.println("Pratice1 class Main method "+Demo.id);
    }
}
