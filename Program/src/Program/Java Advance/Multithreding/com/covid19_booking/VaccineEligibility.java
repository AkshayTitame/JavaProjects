package com.covid19_booking;

public class VaccineEligibility extends RuntimeException
{
    private int age;
    private boolean hasHealthCondition;

    public VaccineEligibility(int age, boolean hasHealthCondition)
    {
        this.age = age;
        this.hasHealthCondition = hasHealthCondition;
    }
    public void isEligible()
    {
        if(age>=18 || age<=60)
        {
            System.out.println("You are Eligible for the Vaccine");
        }
        else {
            try {
                    throw new VaccineEligibility(age,hasHealthCondition);
            }catch (VaccineEligibility e)
            {
                System.out.println("Your are not Eligible for the Vaccine your age is : "+age );
            }
        }
    }
}
