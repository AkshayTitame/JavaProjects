package com.exception_handling;

public class ArrayStoreExample {
    public static void main(String[] args) {
    storeObject();
    }
    public static void storeObject(){
        try
        {
            Object[] arr = new String[10];
            arr[0] = "Hello";
            arr[1] = "World";
            arr[2] = 123;
        }
        catch (ArrayStoreException e)
        {
            //e.printStackTrace();
            System.out.println("ArrayStoreException Caught:incompatable type:"+e.getMessage()+"cannot be stored in an array of"+e.getLocalizedMessage().getClass());
            //System.err.println(""+e.toString());

        }
    }
}
