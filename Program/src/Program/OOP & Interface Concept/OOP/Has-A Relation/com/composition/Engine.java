package com.composition;

public class Engine {
    private String engineType;
    private int engineTq;

    public Engine(String engineType, int engineTq){
        this.engineType = engineType;
        this.engineTq = engineTq;

    }

    public String toString() {
            return "\nEngine Type Is: "+engineType+"\nEngine Tq: "+engineTq;

    }
}
