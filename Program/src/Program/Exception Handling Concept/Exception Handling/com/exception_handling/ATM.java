package com.exception_handling;
import java.util.Scanner;



class InsufficientFundsException extends Exception
{
    public InsufficientFundsException(String arg)
    {

    }
}
class InvalidAmountException extends RuntimeException
{
    public InvalidAmountException(String arg)
    {

    }
}
class AccountNotFoundException extends Exception
{
    public AccountNotFoundException(String arg)
    {

    }
}
class LoanNotAllowedException extends RuntimeException
{
    public LoanNotAllowedException(String arg)
    {

    }
}
interface Bank
{
    void deposit(double amount);
    void withdraw(double amount) throws InsufficientFundsException;
    void transfer(BankAccount toAccount,double amount) throws InsufficientFundsException, AccountNotFoundException;
    void applyForLoan(double amount);
    double getBalance();
}


 class BankAccount implements Bank
{
    private long accountNumber;
    private double balance;
    public BankAccount(long accountNumber,double balance)
    {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    @Override
    public void deposit(double amount)
    {
        if(amount<=0)
        {
            throw new InvalidAmountException("Sorry You are Enter Amount is less than Zero");
        }
            balance=balance+amount;

    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException
    {
        if(amount>balance)
        {
            throw new InsufficientFundsException("Amount is less then Balance");
        }

            balance = balance-amount;
    }

    @Override
    public void transfer(BankAccount toAccount, double amount) throws InsufficientFundsException,AccountNotFoundException
    {
                if(amount>balance){
                    throw new InsufficientFundsException("Amount is less then Balance");
                }

                if(toAccount==null){
                    throw new AccountNotFoundException("Account not found");
                }
                if(amount<=0){
                    throw new InvalidAmountException("");
                }
                this.withdraw(amount);
                toAccount.deposit(amount);

    }

    @Override
    public void applyForLoan(double amount)
    {

        if(amount<=0){
            throw new InvalidAmountException("Amount is less then 0");
        }
    }

    @Override
    public double getBalance() {
        
        return balance;
    }
}


class Customer
{
        private String name ;
        private BankAccount account;

    public Customer(BankAccount account, String name)
    {
        this.account = account;
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public BankAccount getAccount()
    {
        return account;
    }
}

public class ATM
{

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        BankAccount acc1 = new BankAccount(1111, 60000);
        BankAccount acc2 = new BankAccount(2222, 3000);
        Customer c1 = new Customer(acc1, "Alice");
        Customer c2 = new Customer(acc2, "Bob");
        System.out.println("\t\t\t\tSelect Your Choice ");
        System.out.println("\t\t1)Deposit");
        System.out.println("\t\t2)Withdraw");
        System.out.println("\t\t3)Transfer");
        System.out.println("\t\t4)Loan Application");
        System.out.println("\t\t5)Check Balance");
        System.out.println("\t\t6)Exit");

        System.out.println("Enter What You Want");
        int choice = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Customer Name : ");
        String name = sc.nextLine();
        Customer currentCustomer = null;
        BankAccount account;


            if (name.equalsIgnoreCase(c1.getName())) currentCustomer = c1;
            if (name.equalsIgnoreCase(c2.getName())) currentCustomer = c2;


        double amount = 0;

        account = currentCustomer.getAccount();


    try {
        switch (choice) {
            case 1:
                System.out.println("Enter Your Amount to Deposit : ");
                amount = sc.nextDouble();
                account.deposit(amount);
                System.out.println("Deposit Successful. new Balance : " + account.getBalance());
                break;
            case 2:
                System.out.print("Enter Your Amount to What You Withdraw : ");
                amount = sc.nextDouble();
                account.withdraw(amount);
                break;

            case 3:
                System.out.print("Enter Amount How much You Transfer : ");
                amount = sc.nextDouble();
                BankAccount toAccount = (account == acc1) ? acc2 : acc1;
                account.transfer(toAccount,amount);
                System.out.println("Transfer Successful. New Balance : "+account.getBalance());


        }
        }
    catch (InvalidAmountException | InsufficientFundsException | AccountNotFoundException e)
    {
        System.out.println("Transaction Failed : "+e.getMessage());
    }

    }
}




