package com.library_management_system;

import java.util.ArrayList;

public class Library
{
    private ArrayList<Book> books;

    public Library()
    {
        this.books = new ArrayList<>();   // composition
    }

    public void addBook(Book book)
    {
       if(searchBookByISBN(book.getInbn()) !=null)
       {
           System.out.println("Book with the Same ISBN "+book.getInbn()+" Already exists.");
       }
       else{
           books.add(book);
           System.out.println("Book added Successfully");
       }
    }

    private Book searchBookByISBN(long isbn)
    {
        for(Book book : books){
            if(book.getInbn()==isbn)
            {
                return book;
            }
        }
        return null;
    }

    public void displayAllBooks()
    {
        if(books.isEmpty())
        {
            System.out.println("No books available in the library ");
        }
        else
        {
            for(Book book : books){
                System.out.println(book.displayBook());
            }
        }
    }

    public void updateBookQuantityByISBN(long isbn, int quantity)
    {
        Book book = searchBookByISBN(isbn);
        if(book == null){
            System.out.println("Book with IsBN "+isbn+" Not found.");
        }
        else if (quantity<=0){
            System.out.println("Invalid Quantity");
        }
        else {
           book.setQuantity(book.getQuantity()+quantity);
            System.out.println("Quantity update Successfully.new Quantity..." +quantity);
        }
    }

    public void deleteBookByTitle(String title)
    {
        if(title.isBlank()||title == null)
        {
            System.err.println("Please Enter the Name of the Book ");
        }
        boolean removed = books.removeIf(book -> book.getTitle().equalsIgnoreCase(title));
        if(removed)
        {
            System.out.println(title+"Book has removed successfully....");
        }
        else {
            System.out.println("Book with title " + title + " Not found.");
        }
    }
}
