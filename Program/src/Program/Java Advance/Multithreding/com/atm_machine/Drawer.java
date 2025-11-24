package com.atm_machine;

public class Drawer extends Thread
{
    private Account account;

    public Drawer(Account account)
    {
        this.account = account;
    }

    @Override
    public void run()
    {
        int arr[] = {15000, 20000, 15000, 30000, 150000};

        for (int val : arr)
        {
            account.withdraw(val);
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                System.out.println("Sorry");
            }
        }

    }
}
