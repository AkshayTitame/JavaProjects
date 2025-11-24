package com.initialization_order_of_nonstaticblock;
class Demo2{
    private int a = 100;
    {
        a = 200;
    }
    public Demo2(){
        a = 300;
    }

    public int getA(){
        return this.a;
    }


}
public class Practice2 {
    public static void main(String[] args) {
        Demo2  d = new Demo2();
        System.out.println("The Value of the Program is : "+d.getA());
    }
}
