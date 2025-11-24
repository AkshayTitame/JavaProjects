package com.demo;

public class Demo4 {

        private volatile boolean flag = false;

    public static void main(String[] args)
    {
        Thread t = new Thread( () ->
        {
            try{
                System.out.println("Writer Thread Started ");
                Thread.sleep(1000);


            }catch (InterruptedException e){
                System.out.println("Sorry");
            }

        });
        t.start();

    }
}
