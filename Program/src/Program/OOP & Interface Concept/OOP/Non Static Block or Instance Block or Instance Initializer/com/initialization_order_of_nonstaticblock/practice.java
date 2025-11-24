package com.initialization_order_of_nonstaticblock;
class Demo{
    private int a = 100;
    {
        a = 200;
    }
    public int getA(){
        return this.a;
    }
}
public class practice {
    public static void main(String[] args) {

        Demo d = new Demo();
        System.out.println("The Value is : "+d.getA());
    }
}
