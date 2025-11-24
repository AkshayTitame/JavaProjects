package com.ola_riding_app;

public class PaymentProcessing extends Thread{
    @Override
    public void run(){
        System.out.println("Processing Payment");
        try {
            Thread.sleep(2000);
            System.out.println("Payment Successful !!!!");

        }
        catch (InterruptedException e){
            System.out.println("Sorry for the Interrpted");
        }
    }
}
