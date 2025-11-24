package com.linkedlist;

import java.util.ArrayList;
import java.util.LinkedList;

public class Demo1
{
    public static void main(String[] args) {
        final int iterationLenght = 100000;

        long startTime = System.currentTimeMillis();

        ArrayList<Integer> al = new ArrayList<>();
        for(int i = 0; i<iterationLenght; i++)
        {
            al.add(0,i);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("time taken by ArrayList class : "+(endTime-startTime));

        startTime = System.currentTimeMillis();

        LinkedList<Integer> ll = new LinkedList<>();
        for(int i = 0; i<iterationLenght; i++)
        {
            ll.add(0,i);
        }
        endTime = System.currentTimeMillis();
        System.out.println("time taken by LinkedList class : "+(endTime-startTime));




    }
}
