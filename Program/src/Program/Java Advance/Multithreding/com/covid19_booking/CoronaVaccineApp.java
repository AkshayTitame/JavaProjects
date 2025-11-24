package com.covid19_booking;


public class CoronaVaccineApp
{
    public static void main(String[] args) {

        String name1 = "Akshay";
//        String name2 = "Ramesh";

        int akshayAge = 20;
        boolean healthConditionAkshay = true;

        int rameshAge = 15;
        boolean healthConditionRamesh= false;

        User user1 = new User(name1,akshayAge,healthConditionAkshay);
//        User user2 = new User(name2,rameshAge,healthConditionRamesh);

        Runnable r1 = new Runnable()
        {
            @Override
            public void run() {
                user1.isEligible();
                user1.bookDose();
            }
        };

//        Runnable r2 = new Runnable()
//        {
//            @Override
//            public void run() {
//                user2.isEligible();
//                user2.bookDose();
//            }
//        };

        Thread t1 = new Thread(r1);
//        Thread t2 = new Thread(r2);

        t1.start();
//        t2.start();

    }
}
