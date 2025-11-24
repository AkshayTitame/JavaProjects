package com.static_block;
class Test{
    public int id;

    public  Test(int id){
        this.id = id;

    }
    public static void showData()
    {
//        System.out.println("the value of Id is : "+id);         // we can't access the non static field form the static method, block because id belongs to an object, not the class.
    }
}

public class Practice5 {
    public static void main(String[] args) {


        Test t = new Test(10);
        Test.showData();

    }
}
