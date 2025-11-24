package com.car_module;

public class Car implements Runnable
{
    String name;
    PetrolPump petrolPump;

    public Car(String name)
    {
        this.name = name;

    }

    public void run(){
        PetrolPump pp = new PetrolPump();
        pp.refillCar(name);
    }
}
