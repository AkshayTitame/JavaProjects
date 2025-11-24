package com.static_block;
class Alpha1{
    protected int id=100;

}
class Beta2 extends Alpha1{
    protected int id=200;

    public static void print(){
        Beta2 beta = new Beta2();
        System.out.println("The value of the id is : "+beta.id);   //200

        Alpha1 alpha = beta;
        System.out.println("The value of the Id is : "+alpha.id);  //100
    }


}
public class Practice6 {
    public static void main(String[] args) {

        Beta2.print();

    }
}
