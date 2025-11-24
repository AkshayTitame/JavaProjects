package com.demo;


class Test implements Runnable
{
    @Override
    public void run()
    {

        Thread.currentThread().interrupt();
        for (int i=0; i<=10;i++)
    {
        System.out.println("The value of i is : "+i);
        try {
            Thread.sleep(1000);

        } catch (InterruptedException e) {
            System.out.println("Thread is Interrputd ");
            Thread.currentThread().interrupt();
        }
    }
        Thread t = new Thread(new Test());
        System.out.println("Current State : "+t.getState());

    }


}
public class Demo1
{
    public static void main(String[] args) {
        Test t = new Test();
        Thread thread = new Thread(t);
        thread.start();

        thread.interrupt();
        System.out.println("Thead State is : "+thread.getState());
    }
}
