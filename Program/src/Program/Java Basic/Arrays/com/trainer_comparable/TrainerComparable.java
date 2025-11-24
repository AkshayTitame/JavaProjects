package com.trainer_comparable;

import java.util.Arrays;
import java.util.Scanner;

public class TrainerComparable {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of Arrays : ");
        int size = Integer.parseInt(sc.nextLine());
            Trainer[] trainers = new Trainer[size];
//            int element = 1;
           for (int i = 0;i<size;i++){
               System.out.println("Enter the Element : "+i);
               System.out.print("Enter the id : ");
               int id = Integer.parseInt(sc.nextLine());
               System.out.print("Enter the Name : ");
               String name = sc.nextLine();
               System.out.print("Enter the Salary : ");
               Double salary = Double.parseDouble(sc.nextLine());
               System.out.print("Enter the ex-Year : ");
               int exYear =Integer.parseInt(sc.nextLine());

               trainers[i]= new Trainer(id,name,salary,exYear);

           }

           Arrays.sort(trainers);
        System.out.println("After Sorting the Array Using the Ex Year : ");

        for(Trainer trainer : trainers)
        {
            System.out.println(trainer);
        }

    }
}
