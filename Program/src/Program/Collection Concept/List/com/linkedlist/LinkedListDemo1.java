package com.linkedlist;

import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListDemo1
{
    public static void main(String[] args) {
        final int ITERATION = 100000;
        long startTime = System.currentTimeMillis();

        ArrayList<Integer> al  = new ArrayList<>();

        for(int i = 0; i<=ITERATION; i++){
            al.add(0,i);
        }
        long endingTime = System.currentTimeMillis();
        System.out.println("Time taken by ArrayList class : "+ (endingTime-startTime));

        startTime = System.currentTimeMillis();
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i<ITERATION; i++){
            list.add(0,i);

        }
        endingTime = System.currentTimeMillis();
        System.out.println("Time taken by linkedList class : "+(endingTime-startTime));
    }
}
