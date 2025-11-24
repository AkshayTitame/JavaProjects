package com.covid19_booking;

public class User
{
    private String name;
    private VaccineEligibility vaccineEligibility;
    private DoseBooking doseBooking;

    public User(String name,int age, boolean hasHealthCondition)
    {
        this.doseBooking = new DoseBooking();
        this.name = name;
        this.vaccineEligibility = new VaccineEligibility(age, hasHealthCondition);
    }
    public void isEligible()
    {
        vaccineEligibility.isEligible();
    }
    public void bookDose()
    {
        doseBooking.bookDose();
//        doseBooking.isDoseBooked();
    }


}



