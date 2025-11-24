package com.static_block;
class Alpha{
    static int id;
    static{                             // Static variable Having the Default Value
        System.out.println("Alpha Class Static Block "+id);
    }
}
public class Practice2 {
    public static void main(String[] args) {
        System.out.println(Alpha.id);
    }
}
