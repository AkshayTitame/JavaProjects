package com.factorymethod_singletonclass;
class Singleton{
    private Singleton(){
       System.out.println("Singleton Class Is Crated");
    }

    public static Singleton createObject()
    {
        return new Singleton();
    }
}
public class Practice {
    public static void main(String[] args) {
        Singleton s = Singleton.createObject();

        System.out.println(s);
    }

}
