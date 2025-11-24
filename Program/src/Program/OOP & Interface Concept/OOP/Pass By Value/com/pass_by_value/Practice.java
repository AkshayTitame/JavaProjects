package com.pass_by_value;

class Practice {
    public static void main(String[] args) {
        int x = 110;          // (1) x is a local variable in main()
        displayData(x);       // (2) Passing the value of x to the method
        System.out.println(x);// (3) Prints x from main()
    }
    public static void displayData(int x){
        x = 200;              // (4) Changes only the local copy inside displayData()
    }
}
