package com.covid19_booking;

public class DoseBooking extends RuntimeException
{
    private boolean booked;

    public void bookDose(){
        if(booked)
        {
           throw new RuntimeException("Dose is Already Book");
        }
        booked =true;
        System.out.println("Dose is Booking Successful");
    }
    public boolean isDoseBooked(){
        if(booked){
            return true;
        }
        return false;
    }
}
