// blank final field havaing the default value
package com.blank_final_field;
class Demo2
{
    private final int x ;
    {
        print();
        x= 200;
    }
    public void print(){
        System.out.println("java is programming language " +x);
    }
}
public class Practice2 {
    public static void main(String[] args) {
        Demo2 d = new Demo2();

    }
}
