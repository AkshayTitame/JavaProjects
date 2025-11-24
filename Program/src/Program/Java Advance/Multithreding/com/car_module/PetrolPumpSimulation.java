package com.car_module;

public class PetrolPumpSimulation {
    public static void main(String[] args) throws InterruptedException
    {
        Car []car = new Car[3];
        Thread t1 = new Thread(car[0]);
        t1.start();
        car[0] = new Car("Ford");
        t1.join();

        Thread t2 = new Thread(car[1]);
        car[1] = new Car("Naxon");
        t1.join();
        car[2] = new Car("Naxon");




    }
}
