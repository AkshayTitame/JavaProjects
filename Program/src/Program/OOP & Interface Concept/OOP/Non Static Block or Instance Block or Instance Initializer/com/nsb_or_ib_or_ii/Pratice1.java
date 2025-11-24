package com.nsb_or_ib_or_ii;

class Alpha{
    public Alpha(){
        System.out.println("Super Class Alpha Constructor");
    }
    {
        System.out.println("class Alpha Non Static Block or Instance Block and Instance Initializer");
    }
}
class Beta extends Alpha{

    public Beta(){
//        super();  //  The rule: the first line of a constructor must be either super(...) or this(...), not both.
        this(11);
        System.out.println("Beta class Constructor Body");
    }
    public Beta(int a){
        super();
        System.out.println("Overloaded Constructor Beta class "+a);
    }

    {
        System.out.println("class Beta Non Static Block or Instance Block and Instance Initializer"); // Note : the Non Static Block added Parametrized Constructor only
    }
}


class Main {
    public static void main(String[] args) {
        Beta b = new Beta();

    }
}

// Output
//class Alpha Non Static Block or Instance Block and Instance Initializer
//Super Class Alpha Constructor
//class Beta Non Static Block or Instance Block and Instance Initializer
//Overloaded Constructor Beta class 11
//Beta class Constructor Body

