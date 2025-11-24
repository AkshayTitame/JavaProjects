package com.demo;

public class Demo3 {
    public static void main(String[] args) {
        String str1 = new String("Ameerpet");
        String str2 = new String("S R Nagar");

        Thread t1 = new Thread()
        {
            @Override
            public void run()
            {
                synchronized (str1) {
                    System.out.println("Thread 1 : locked Resource 1");
                    try {
                        Thread.sleep(1000);

                    } catch (InterruptedException e) {
                        System.out.println("Sorry");
                    }


                    synchronized (str2) {
                        System.out.println("Thread 1 : locked resource 2 ");
                    }
                }
            }

        };
        Thread t2 = new Thread()
        {
            @Override
            public void run()
            {
                synchronized (str2) {
                    System.out.println("Thread 2 : locked Resource 2");
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        System.out.println("Sorry");
                    }


                    synchronized (str1) {
                        System.out.println("Thread 2 : locked resource 2 ");
                    }
                }

            }

        };

        t1.start();
        t2.start();
    }
}
