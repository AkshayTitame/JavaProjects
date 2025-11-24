package com.bookdepo;

import java.util.Scanner;
import java.util.Vector;

public class LibraryManagement
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select From the Menu : ");
        System.out.println("1) Display Books Available in the Library ");
        System.out.println("2) Search a Book in the Library : ");
        System.out.println("3) Issue a Book from the Library : ");
        System.out.println(" 4) Exit from the application : ");


        Vector <Book> books = new Vector<>();
        books.add(new Book(101,"Core Java","Mr = James"));
        books.add(new Book(102,"Adv Java","Mr = Honny"));
        books.add(new Book(103,"Head First Java","Mr = Miss Kathy Sierra"));
        books.add(new Book(104,"Programming in c","Mr = Denis"));

        Library li = new Library();

        boolean flag = true;


        while (flag)
        {
        System.out.println("Please Enter Your Choice: ");
        int choice = Integer.parseInt(sc.nextLine());
        switch (choice) {
            case 1: {
                li.displayAvailableBooks(books);
                break;
            }
            case 2: {
                System.out.println("Enter the Book name What you want : ");
                String name = sc.nextLine();
                li.searchBook(books, name);
                break;
            }
            case 3: {
                System.out.println("Enter the Id : ");
                int id = Integer.parseInt(sc.nextLine());
                li.issueBook(books, id);
                break;

            }

            case 4:{
                flag = false;
                System.out.println("Thanks Your for the Visiting.......");
                break;

            }
            default:{
                System.out.println("Sorry please Enter the Above menu : ");
            }
        }
    }

    }
}
