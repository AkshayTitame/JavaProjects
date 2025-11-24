package com.demo;
class Test1 implements  Runnable
{
    @Override
    public void run()
    {
        String name = Thread.currentThread().getName();
       for(int i = 0; i<=10; i++)
       {
           try {
               Thread.sleep(1000);
           }
           catch (InterruptedException e){
               System.out.println("Sorry");
           }
           System.out.println(i+ " By "+name);

       }

    }
}
public class Demo2
{
    public static void main(String[] args)throws  InterruptedException
    {
        Thread t = new Thread(new Test1(),"Chaild");
        t.start();
        t.join();

        String name = Thread.currentThread().getName();
        for(int i = 0; i<=10; i++)
        {
            try {
                Thread.sleep(1500);
            }
            catch (InterruptedException e){
                System.out.println("Sorry");
            }
            System.out.println(i+ " By "+name);

        }

    }
}
