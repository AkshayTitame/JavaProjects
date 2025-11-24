package com.product_opration;

import java.util.ArrayList;

public class Demo
{
    public static void main(String[] args)
    {


       ArrayList<Product> listOfProduct = new ArrayList<>();
        listOfProduct.add(new Product(101,"Mobile",25000D));
        listOfProduct.add(new Product(102,"Laptop",45000D));
        listOfProduct.add(new Product(101,"Headphone",5000D));
        listOfProduct.add(new Product(101,"Tab",68000D));
        listOfProduct.add(new Product(101,"LCD",35000D));

        listOfProduct.sort((p1,p2) -> p1.compareTo(p2));

        listOfProduct.forEach(System.out::println);






    }
}
