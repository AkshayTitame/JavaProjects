package com.static_block;

public class Practice {    // First load the class in the Class Area/Method Area (ClassLoader Subsystem) at the time loading the class execute the static block and then execute the main Method

    public static void main(String[] args) {

        System.out.println("Main method Static Block......");

    }
    static {
        System.out.println("Practice class Static Block.........");
    }
}
