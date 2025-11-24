package com.itc;
class Student
{
    private double balance = 10000;

    public synchronized void withdraw(double amount)
    {
        if(amount>balance)
        {
            try {
                wait();
            }
            catch (InterruptedException e){

            }

        }
        balance = balance - amount;

        System.out.println("Your withdraw amount is : "+amount+" Your Balance is : "+balance);

        notify();

    }

    public synchronized void deposit(double amount)
    {
        balance = balance + amount;
        System.out.println("Your Amount is Deposit is :"+amount+" Your Balance is : "+balance);
        notify();
    }

    public double getData(){
        return this.balance;
    }

}

public class Demo
{
    public static void main(String[] args) throws InterruptedException
    {
        System.out.println("Main thread Started ......");
        Student s = new Student();
//        Thread t1 = new Thread();
//        t1.start();

        Thread son = new Thread(){
            @Override
            public void run() {
                s.withdraw(5000);
            }
        };
        son.start();

//        Thread father = new Thread(){
//            @Override
//            public void run() {
//                s.deposit(10000);
//            }
//        };

    Runnable father = () -> {
        s.deposit(10000);
    };
    Thread t = new Thread(father);
    t.start();





        System.out.println(s.getData());
        System.out.println("Main Thread Ended.....");


    }
}
