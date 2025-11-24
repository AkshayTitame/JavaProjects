package com.restorant;

public class RestaurantSystem
{
    public static void main(String[] args) throws InterruptedException
    {
        System.out.println("Welcome to KFC Restaurant!!!");
        Restaurant r = new Restaurant("KFC");

        Waiter w = new Waiter(r);
        w.acceptOrder("Fried Chicken");
        Chef c = new Chef(r);


        w.start();
        Thread.sleep(500);
        c.start();
        w.join();
        c.join();




    }

}
