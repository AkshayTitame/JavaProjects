package com.blank_final_field;
class Test2{
    private final String x;
    public Test2(){
    }
    public Test2(String x){

    }
    {
        x = "100";
    }
    public String toString(){
        return "The value of the x is the "+x;
    }
}
public class Practice4 {
    public static void main(String[] args) {
        Test2 t = new Test2();
        System.out.println(t);

        Test2 t2 = new Test2(null);
        System.out.println(t2);


    }
}
