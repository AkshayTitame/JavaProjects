package com.ipl_auction;

import java.util.ArrayList;
import java.util.Iterator;

record Player(Integer id,String name, Double basePrice)
{

}
class IPLAuction{
    private String iplTeam;
    private ArrayList<Player> arrayList;

    public IPLAuction(String iplTeam)
    {
        this.iplTeam = iplTeam;
        this.arrayList = new ArrayList<Player>();
    }
    public void addPlayer(Player player){
        arrayList.add(player);
    }

    public void displayAllThePlayers(){
        System.out.println("All the Players "+iplTeam);
        arrayList.forEach(player -> System.out.println(player));
    }
    public void reainOrRemove()
    {
        Iterator<Player> iterator = arrayList.iterator();

        while (iterator.hasNext()){
            Player player = iterator.next();
            if(player.basePrice()>50000){
                iterator.remove();
            }
        }

    }


}

public class Demo
{
    public static void main(String[] args)
    {
        IPLAuction ipl = new IPLAuction("MI");

        ipl.addPlayer(new Player(45,"Rohit",45000D));
        ipl.addPlayer(new Player(12,"Virat",50000D));
        ipl.addPlayer(new Player(45,"Surya",20000D));
        ipl.addPlayer(new Player(45,"Bhumrah",52000D));
        ipl.addPlayer(new Player(45,"Hed",25000D));

        ipl.reainOrRemove();
        ipl.displayAllThePlayers();
    }
}
