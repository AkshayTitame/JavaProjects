package com.static_block;
class Gamma{
    public static void print(){
        i = 500;                     // in order the print the value we need the class name if the static block but if it is the static method so no need the class name becaue the static method exectuion After the static variable and static block
        System.out.println(i);      // in order to print the value it is allow to the before the declaration the static variable because the static variable is load first then the static method execute
    }
    static int i;
}
public class Practice4 {
    public static void main(String[] args) {
        Gamma.print();
    }
}
