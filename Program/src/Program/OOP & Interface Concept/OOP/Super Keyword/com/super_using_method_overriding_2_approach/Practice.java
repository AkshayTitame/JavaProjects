package com.super_using_method_overriding_2_approach;
class Alpha{
    public void show(){
        System.out.println("The Alpha Class show Method ");
    }
}
class Beta extends Alpha{
    public void show(){
        super.show();
        System.out.println("The (Beta is Sub Class of the Alpha and Super class of the Gamma) show Method ");
    }
}
class Gamma extends Beta{
    public void show(){
        super.show();
        System.out.println("The (Gamma is Sub Class of the Beta) Class show Method ");
    }
}
public class Practice {
    public static void main(String[] args) {
        Gamma g = new Gamma();
        g.show();
    }
}
