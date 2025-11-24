package com.bookdepo;
import java.util.ListIterator;
import java.util.Vector;
public class Library
{
    boolean flag=false;
    public void displayAvailableBooks(Vector<Book> books)

    {

        System.out.println("Library Available Books is : ");
            books.forEach(System.out::println);
    }
    public void issueBook(Vector<Book> books, Integer id)
    {
        ListIterator<Book> li = books.listIterator();
        Book book = null;
        while (li.hasNext())
        {
            book = li.next();
            if (book.id() == id)
            {

                li.remove();
                flag = true;

            }
        }
            if(flag){
                System.out.println("Your Book are the Remove : "+book);
            }
            else
            {
                System.err.println("Book is not there in the Library");

            }
    }
    public void searchBook(Vector<Book> books, String name)
    {
        ListIterator <Book>li = books.listIterator();

        boolean flag = false;
        while(li.hasNext()) {
            Book book = li.next();
            if (book.title().equalsIgnoreCase(name) || book.author().equalsIgnoreCase(name)) {
                System.out.println(book);
                flag = true;
            }
        }

        if(!flag)
        {
            System.err.println("Book is not in Library");
        }


    }

}
