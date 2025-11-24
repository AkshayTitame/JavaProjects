package com.aggrigation;

public class College {
    private String collegeName;
    private String collegeLocation;

    public College(String collegeName,String collegeLocation){
        this.collegeName = collegeName;
        this.collegeLocation = collegeLocation;

    }

    public String toString()
    {
        return "\nCollege Name is: "+collegeName+"\nCollege Location is : "+collegeLocation;
    }
}
