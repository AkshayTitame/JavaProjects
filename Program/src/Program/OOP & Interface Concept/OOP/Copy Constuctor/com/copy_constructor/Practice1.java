package com.copy_constructor;

class Product{
   private int productId;
   private String productName;

   public Product(int productId, String productName){
       this.productId = productId;
       this.productName = productName;
   }

   public Product(Product product){
       this.productId = product.productId;
       this.productName = product.productName;
   }

   public String toString(){
       return "Product Id = "+productId+" Product Name= "+productName;
   }
}

public class Practice1 {

    public static void main(String[] args) {
        Product p = new Product(1,"Mobile");
        Product p1 = new Product(p);
        System.out.println(p1);
    }

}
