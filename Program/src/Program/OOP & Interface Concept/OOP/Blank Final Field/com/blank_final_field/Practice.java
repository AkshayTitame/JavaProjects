// IMP Note: the Blank final Field is initialized only one Time
package com.blank_final_field;
class Demo{

     final String name;
     public Demo(){
//         name =  "Akshay";
     }
    {
        name = "Rushi";
    }

}
public class Practice {
    public static void main(String[] args) {
        Demo d = new Demo();
        System.out.println(d.name);
    }
}
