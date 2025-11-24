package com.method_overloading;
class Demo{
    public void show(){
        System.out.println("The Demo class Method Show ");
    }
    public Demo show(int a){
        return new Demo();                  // Definition: when we write two or more than two method in the same class with the same name but different parameter and same return type as well and different return type
                                            //  Method Overloading can we write the any type of the return type but the parameter must be different
                                            // this method call the default contractor added by java compiler
                                            // Both (Overloadded method) return type me be same or me not be same
    }
    public String toString(){
        return "Demo class Default constructor call by above given show method";
    }
}

public class Practice1
{
    public static void main(String[] args) {

        Demo a = new Demo();
        a.show();
        a.show(10);
        System.out.println(a.show(10));

    }
}

