package com.garbage_collector;
class Alpha{
    public int id;
    public String productName;
    private Alpha(int id, String productName)
    {
        this.id = id;
        this.productName = productName;
    }

    public static Alpha crateObject()
    {
        return new Alpha(1,"Mobile");
    }
    public String toString(){
        return "Id = "+id+" Name = "+productName;
    }
}
public class Pratice3
{
    public static void main(String[] args) {
        Alpha a = Alpha.crateObject();
        System.out.println(a);

    }
}
