package com.collection_methods_11.Collection;

import java.util.*;
public class Demo
{
    public static void main(String[] args)
    {
        ArrayList<String> al = new ArrayList<>();
        al.add("google");
        al.add("Naresh");
        al.add("Information");
        al.add("Technology");
        for(int i=0;i<al.size();i++) {
            System.out.print(al.get(i).substring(0,6));
        }

        ArrayList al1 = null;
        al1.contains(10);
        Collection c  = new ArrayList();
        c.contains(10);
        c.retainAll(c);

    }
}
