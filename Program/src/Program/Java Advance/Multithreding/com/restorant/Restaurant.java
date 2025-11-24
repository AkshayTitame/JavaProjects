package com.restorant;

public class Restaurant
{
    private String name;
    private String order;
    private boolean isOrderReady = false;

    public Restaurant( String name)
    {
        this.name = name;
    }

    public synchronized void placeOrder(String order)
    {
        this.order = order;
        System.out.println("Waiter: Placed order for " + order);
            try {

                if(!isOrderReady)
                {
                    wait();
                }
            } catch (InterruptedException e) {
                System.out.println("Exception Interrupted");
            }

        System.out.println("Waiter: serve the order : "+order);


    }
    public synchronized void prepareOrder()
    {
        System.out.println("Chef: Preparing "+order);
        try
        {
            Thread.sleep(3000);
        }
        catch (InterruptedException e)
        {
            System.out.println("Exception Interrupted");
        }
        isOrderReady = true;
        System.out.println("Chef: "+order+" is Ready");
        notify();

    }

    public String getRestaurantName()
    {
        return name;
    }


}
