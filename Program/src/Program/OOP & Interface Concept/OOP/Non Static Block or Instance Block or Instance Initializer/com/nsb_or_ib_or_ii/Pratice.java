package com.nsb_or_ib_or_ii;
//Note Constructor First Line is Meant for the Super()(Super Of) and Second line is always execute the Non Static Block or Instance Block and Instance Initializer
class Demo{
    public Demo(){
        System.out.println("Constructor Body");
    }

    {
        System.out.println("Non Static Block or Instance Block and Instance Initilizer");
    }
}


class Pratice {
    public static void main(String[] args) {
        Demo e = new Demo();

    }
}