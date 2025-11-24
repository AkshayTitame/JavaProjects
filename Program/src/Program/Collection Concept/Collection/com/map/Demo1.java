package com.map;

import java.util.HashMap;

public class Demo1
{
    public static void main(String[] args) {
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("A",1);
        hm.put("A",2);
        hm.put(new String("A"), 5);
        System.out.println(hm);
        System.out.println(hm.size());

        HashMap<Byte,Integer> hm1 = new HashMap<>();
//        hm1.put(127,1);
//        hm1.put(128,2);

        StringBuilder sb = new StringBuilder();
        sb.hashCode();
        sb.insert(1,"hasd");
        System.out.println(sb);

        System.out.println(hm1);












    }
}
