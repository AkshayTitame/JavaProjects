package com.linkedlist;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Demo4InsertionDeletion
{
    public static void main(String[] args)
    {
        List<Integer> linkedList = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("Linked List : " +linkedList);
            System.out.println("1 Insert Element : ");
            System.out.println("2 Delete Element : ");
            System.out.println("3 Display Element : ");
            System.out.println("4 Exit : ");

            System.out.println("Enter Your Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice)
            {
                case 1:
                    System.out.println("Enter the Element to Insert : ");
                    int elementToAdd = Integer.parseInt(sc.nextLine());
                    linkedList.add(elementToAdd);
                    System.out.println("Element is insert Successfully.....");
                    break;

                case 2:
                    if(linkedList.isEmpty()){
                        System.out.println("Linked list is empty ");
                    }
                    else {
                        System.out.println("Enter the Element what your Delete:");
                        int elementToDelete = Integer.parseInt(sc.nextLine());

                       boolean remove = linkedList.remove(Integer.valueOf(elementToDelete));

                        if(remove)
                        {
                            System.out.println("Element "+elementToDelete+" Delete Successful");
                        }
                        else {
                            System.out.println("Element "+elementToDelete+" Element is not There ");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Element in the Linked List : ");
                    linkedList.forEach(System.out::println);
                    break;

                case 4:
                    System.out.println("Exiting the Program.....");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice Please Try again...");


            }
        }
    }
}
