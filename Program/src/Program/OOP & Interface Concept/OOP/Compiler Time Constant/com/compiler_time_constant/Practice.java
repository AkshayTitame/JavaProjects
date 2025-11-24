package com.compiler_time_constant;
class Manager{
    public static final int id =10 ;
    static{                     // Compiler time constant: is the at the variable declaration time assassin the value it is called the Compiler time constant
        System.out.println("Compiler time constant");
    }

}
public class Practice {
    public static void main(String[] args) {
        System.out.println(Manager.id);

    }
}
