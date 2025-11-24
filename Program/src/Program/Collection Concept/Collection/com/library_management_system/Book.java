package com.library_management_system;

public class Book
{
    private final String title;
    private final String author;
    private long inbn;                 // ISBN - International standard Book Number
    private final double price;
    private int quantity;

    public Book(String title, String author, long inbn, double price, int quantity) {
        this.title = title;
        this.author = author;
        this.inbn = inbn;
        this.price = price;
        this.quantity = quantity;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public long getInbn() {
        return inbn;
    }

    public void setInbn(long inbn)
    {
        this.inbn = inbn;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String displayBook(){
        return "Title = "+title+" Author = "+author+" isbn = "+inbn+" price = "+price+" Quntity "+quantity;
    }

}
