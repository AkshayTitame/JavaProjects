package com.method_overloading;
class Alpha{
    public void show(){
        System.out.println("The Alpha class Method Show ");
    }
    public void show(int a){
        System.out.println("The Alpha class Overloaded method show "+a);
    }
}

public class Practice
{
    public static void main(String[] args) {

        Alpha a = new Alpha();
        a.show();
        a.show(10);

    }
}
