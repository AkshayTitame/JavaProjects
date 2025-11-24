package com.file_creation;

import java.io.File;


public class CreateFileDemo
{
    public static void main(String[] args) {
        try{
            File file = new File("D:\\Programming Language Code NIT\\Java Intellij\\Java Program\\Program\\src\\Program\\File Handling\\Files\\new\\Batch46.txt");

            file.getParentFile().mkdirs();

            if(file.exists()){
                System.out.println("File is Available : "+file.getName());
            }
            else{
                System.out.println("File is not Create");
            }

            if(file.createNewFile()){
                System.out.println("File is created....."+file.getName());
            }
            else{
                System.out.println("File is already existing");
            }
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Sorry IO Exception is Encounter");
        }
    }
}
