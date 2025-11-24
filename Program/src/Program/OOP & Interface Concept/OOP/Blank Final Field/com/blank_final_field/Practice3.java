package com.blank_final_field;
class Test{
    private final int x ;
    public Test(){
        x = 40000;
    }
    public Test(int x){
        this.x = x;
    }
    public String toString(){
        return "the x value is the "+x;
    }
}
public class Practice3 {
    public static void main(String[] args) {
        Test t = new Test();
        System.out.println(t);

        Test t1 = new Test(50000);
        System.out.println(t1);
    }
}
