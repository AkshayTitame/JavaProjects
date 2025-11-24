package com.super_variable_hiding_1_approach;

// we can use the super keyword 3 ways
// the Above Program is the super Class Variable Hiding

class Student{
    protected int id = 500;
                                                // Super Keyword Definition : when we are accessing the Super class fields and Methods and Constroctor, then we should go with the super keyword

}
class Worker extends Student{
    protected int id = 700;


    public void print(){
        System.out.println("the base class id is the: "+this.id);
        System.out.println("The Super class id is the "+super.id);
    }
}
public class Practice {
    public static void main(String[] args) {
    Worker w = new Worker();
    w.print();
    }
}
