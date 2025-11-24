package com.map;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Map;

public class Demo {
    public static void main(String[] args) {

        HashMap<Integer, String> hm = new HashMap<>();

        hm.put(1,"Akshay");
        hm.put(2,"Rushi");
        hm.put(3,"Ravi");
        hm.put(4,"Balu");
        hm.put(1,"Kunal");
        hm.put(5,"Sopan");

//        if(hm.putIfAbsent(5,"Rahul")==null){
//            System.out.println("Added Successful");
//        }
//        else System.out.println("Already that is their ");


//        System.out.println( hm.get(1));

//        System.out.println(hm.getOrDefault(5,"This key is not There"));

//        System.out.println(hm.containsKey(5));

//        System.out.println(hm.containsValue("Ravi"));

//        System.out.println(hm.size());
//        System.out.println(hm.remove(5));

//        hm.clear();
//        System.out.println(hm.isEmpty());

        HashMap<Integer,String> hm2 = new HashMap<>();
        hm2.put(11,"Pooja");
        hm2.put(2,"Kajol");
        hm2.put(3,"Swati");
        hm2.put(7,"Neha");

//        hm2.putAll(hm);
//        hm.putAll(hm2);

//        hm.forEach((num,name)-> System.out.println(num+" => "+name));

//        System.out.println(hm.computeIfAbsent(21, key -> "Kalu"));
//        System.out.println(hm.computeIfPresent(1, (key,val) -> val+"Kalu"));

//        System.out.println(hm.keySet());
//        System.out.println(hm.values());

        System.out.println(hm.entrySet());

        for (Map.Entry<Integer, String> integerStringEntry : hm.entrySet()) {
            System.out.println(integerStringEntry);
        }


        System.out.println(hm);







    }
}
