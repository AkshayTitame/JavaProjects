package com.inheritace_single_inheritace;


class Alpha{
    private int id;
    private String name;

    public void addData(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
}
class Beta extends Alpha{

    public void getData(){
        System.out.println("the value of the id is : "+getId());
        System.out.println("the value of the id is : "+getName());
    }
}
public class Pratice {

    public static void main(String[] args) {
        Beta b = new Beta();
        b.addData(10,"Akshay");
        b.getData();

    }

}
