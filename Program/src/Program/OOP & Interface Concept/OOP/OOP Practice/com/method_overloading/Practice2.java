package com.method_overloading;
class Demo2{
    public double print(){
        return 0.0;
    }
    public byte print(byte a){
        return a;
    }
}
public class Practice2 {
    public static void main(String[] args) {
        Demo2 d = new Demo2();
        System.out.println(d.print());
        System.out.println(d.print((byte)10));
    }
}
