package com.ola_riding_app;

public class DriverAssignment extends Thread
{
    @Override
    public void run()
    {
        try {
            Thread.sleep(2500);
            System.out.println("Searching for nearby drivers...");
            Thread.sleep(500);
            System.out.println("Driver Found and Assigned");
        }
        catch (InterruptedException e){
            System.out.println("Sorry for Interrupted");
        }
    }
}
