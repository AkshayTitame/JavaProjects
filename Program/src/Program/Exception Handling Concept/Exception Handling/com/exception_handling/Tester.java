package com.exception_handling;
 class ParentClass {
    public void loadingClass(String str) throws ClassNotFoundException
    {
        Class.forName(str);
        System.out.println(str+ "Class Lodded Succesfully");
    }
}
class ChildClass extends ParentClass
{
    public void loadingClass(String str) throws ClassNotFoundException
    {
        if(str==null || str.trim().isEmpty()){
            try {
                throw new IllegalArgumentException("Error: Class not found - null");

            }
            catch (IllegalArgumentException e){
                System.out.println(e.toString());
            }
        }
        super.loadingClass(str);
    }
}
public class Tester{
    public static void main(String[] args)
    {
     ChildClass cc = new ChildClass();
     try {

            Class.forName("com.exception_handling.ChildClass");
     }
     catch (ClassNotFoundException e){
         System.out.println("Please Enter Fully Qulified Name ");
     }
     catch (IllegalArgumentException e){
         System.out.println(e.getMessage());
     }
    }
}
