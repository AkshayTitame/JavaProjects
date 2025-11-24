package com.atm_machine;

public class Depositor extends Thread
{
    private Account account;

    public Depositor(Account account)
    {
        this.account = account;
    }

    public void run()
    {
        int arr[] = {10000, 20000, 30000, 40000};

        
        for (int val : arr)
        {
            account.deposit(val);
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                System.out.println("Sorry");
            }
            
        }

    }

}
