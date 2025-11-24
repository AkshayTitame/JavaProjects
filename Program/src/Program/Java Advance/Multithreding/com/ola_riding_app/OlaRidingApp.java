package com.ola_riding_app;

public class OlaRidingApp {
    public static void main(String[] args) throws InterruptedException
    {
        DriverAssignment da = new DriverAssignment();
        RideRequest rr = new RideRequest();
        LiveTracking lt = new LiveTracking();
        FareCalculation fc = new FareCalculation();
        PaymentProcessing pp = new PaymentProcessing();
        RatingSystem rs = new RatingSystem();

        rr.start();
        fc.start();
        da.start();
        rr.join();
        lt.start();
        lt.join();
        pp.start();
        pp.join();
        rs.start();

    }
}
