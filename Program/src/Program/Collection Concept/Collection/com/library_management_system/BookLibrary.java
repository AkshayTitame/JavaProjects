package com.library_management_system;

import java.util.Scanner;

public class BookLibrary
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        boolean flag = true;

//        ArrayList <Book>listOfBooks = new ArrayList<>();
//        listOfBooks.add(new Book("Core","Mr Akshay",12345,500,5));
//        listOfBooks.add(new Book("Adv Java","Mr Akshay",45671,500,5));
//        listOfBooks.add(new Book("Html","Mr Akshay",25431,500,5));
//        listOfBooks.add(new Book("C","Mr Akshay",65442,500,5));
//        listOfBooks.add(new Book("SQl","Mr Akshay",75531,500,5));

        while(flag)
        {
            System.out.println("1) Add Book\n" +
                    "2) Display Books\n" +
                    "3) Update Quantity\n" +
                    "4) Delete Book\n" +
                    "5) Exit");


            System.out.print("Please Enter the Above Menu Option : ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Welcome the Book Library");
                    System.out.print("Enter the Title: ");
                    String title = sc.nextLine();
                    System.out.println("Enter the Book Author : ");
                    String author = sc.nextLine();
                    System.out.println("Enter the Book ISBN No: ");
                    long isbn = Long.parseLong(sc.nextLine());
                    System.out.println("Enter the Price : ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.println("Enter the Quantity : ");
                    int quantity = Integer.parseInt(sc.nextLine());


                    lib.addBook(new Book(title, author, isbn, price, quantity));
                    break;


                case 2:
                    lib.displayAllBooks();
                    break;

                case 3:
                    System.out.println("Enter the isbn Number : ");
                    long updateIsbn = Long.parseLong(sc.nextLine());
                    System.out.println("Enter the Quantity : ");
                    int newQuantity = Integer.parseInt(sc.nextLine());
                    lib.updateBookQuantityByISBN(updateIsbn, newQuantity);
                    break;

                case 4:
                    System.out.println("Enter the Book Title : ");
                    String deleteTitle = sc.nextLine().toUpperCase();

                    lib.deleteBookByTitle(deleteTitle);

                    break;


                case 5:

                    flag = false;
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice. please try again. ");

            }
        }

    }
}
