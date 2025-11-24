package com.atm_machine;

public class ATMMachine
{
    public static void main(String[] args) throws InterruptedException
    {

        Account a = new Account();

        Drawer drawer = new Drawer(a);
        drawer.start();
        drawer.join();

        Depositor depositor = new Depositor(a);
        depositor.start();



    }





}
