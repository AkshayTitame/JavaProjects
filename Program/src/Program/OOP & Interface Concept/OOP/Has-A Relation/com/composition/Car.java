package com.composition;

public class Car {
    private String carType;
    private String carColor;
    private String carName;

    private final Engine engine;

    public Car (String carType,String carColor,String carName){
        this.carType = carType;
        this.carColor = carColor;
        this.carName = carName;
        this.engine = new Engine("Diesel",1500);

    }

    public String toString(){
        return "Car Type is: "+carType+"\nCar Color Is: "+carColor+"\nCar Name is: "+carName+engine;
    }



}
