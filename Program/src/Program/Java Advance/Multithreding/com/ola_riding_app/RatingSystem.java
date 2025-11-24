package com.ola_riding_app;

public class RatingSystem extends Thread
{
    @Override
    public void run(){
    try {
        System.out.println("Requesting user rating...");
        Thread.sleep(1000);
        System.out.println("User rated the ride: 5 star");
    }
    catch (InterruptedException e){
        System.out.println("Sorry");
    }
    }
}
