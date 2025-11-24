package com.map;

import java.util.HashMap;

record Product1(Integer id, String name, Double price)
{
        public void finalize(){
            System.out.println("Product Object is ebligible for the Gc");
        }
}
public class Demo10
{
    public static void main(String[] args)
    {
        Product1 p1 = new Product1(1,"Laptop",500D);

//        WeakHashMap<Product1,String> map = new WeakHashMap<>();
        HashMap<Product1, String> map = new HashMap<>();
        map.put(p1,"Pune");
        System.out.println(map);
        p1 = null;
        System.gc();

        try{
            Thread.sleep(5000);
        } catch (InterruptedException e){
            e.printStackTrace();
        }



    }
}
