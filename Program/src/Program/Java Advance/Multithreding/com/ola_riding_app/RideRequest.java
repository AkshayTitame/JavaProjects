package com.ola_riding_app;

public class RideRequest extends Thread
{

    @Override
    public void run()
    {
        System.out.println("User Requested a Ride...");
        try
        {
            Thread.sleep(2000);
        }
        catch (InterruptedException e)
        {
            System.out.println("Sorry for the Wait");
        }
    }
}
