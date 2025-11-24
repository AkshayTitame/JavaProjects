package com.car_module;

public class PetrolPump
{
    public synchronized void refillCar(String carName)
    {
        System.out.println(carName+"Started Refilling...");
        try{
            Thread.sleep(3000);
        }
        catch (InterruptedException e){
            System.out.println(carName+"Thread is Interrputed");
        }
        System.out.println(carName+"Complete Refilling...");
    }
}
