//# Imp Note : Default Value(new Keyword +javac) => Declaration Cum Initialization OR non static block [order] => Constructor body => Method body (not Recommended)
package com.initialization_order_of_nonstaticblock;
class Demo1{

    {
        a = 200;
    }
    public int getA(){
        return this.a;
    }
    private int a = 100;
}
public class Practice1 {
    public static void main(String[] args) {

        Demo1 d = new Demo1();
        System.out.println("The Value is : "+d.getA());
    }
}
