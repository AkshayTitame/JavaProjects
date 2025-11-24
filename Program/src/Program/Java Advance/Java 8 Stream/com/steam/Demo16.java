package com.steam;

import java.util.ArrayList;
import java.util.List;

record Player(Integer id,String name){}
public class Demo16
{
    public static void main(String[] args) {

        List<Player> listOfPlayers = new ArrayList<>();

        listOfPlayers.add(new Player(1,"Virat"));
        listOfPlayers.add(new Player(1,"Rohit"));
        listOfPlayers.add(new Player(1,"Akshay"));
        listOfPlayers.add(new Player(1,"Akshay"));
        listOfPlayers.add(new Player(1,"Rushi"));
        listOfPlayers.add(new Player(1,"Sopan"));
        listOfPlayers.add(new Player(1,"Surykumar"));

        listOfPlayers.stream()
                .map(name -> name.name().toUpperCase())
                .distinct()
                .forEach(System.out::println);
    }
}
