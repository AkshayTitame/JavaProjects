package com.ola_riding_app;

public class FareCalculation extends Thread{
    @Override
    public void run()
    {
        System.out.println("Calculating Estimated Fare ....");
        try {
            Thread.sleep(1500);
            System.out.println("Estimated Fare : 135.75");
        }
        catch (InterruptedException e){
            System.out.println("Sorry for the Interrpted");
        }
    }
}
