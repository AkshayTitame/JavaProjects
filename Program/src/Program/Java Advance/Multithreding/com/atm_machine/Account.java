package com.atm_machine;

public class Account
{
    private int balance = 15200;

    public synchronized void withdraw(int amount)
    {
        while(balance<amount)
        {
            try {
                wait();
            }
            catch (InterruptedException e)
            {
                System.out.println("Sorry");
            }
        }
        this.balance = this.balance - amount;
        notify();

        System.out.println("Your withdraw amount is : "+amount+" Your Balance is : "+this.balance);
    }


    public synchronized void deposit(int amount)
    {
        this.balance = this.balance+amount;

        System.out.println("Your deposit amount : "+amount+" Your Balance is : "+this.balance);

        notify();
    }



}
