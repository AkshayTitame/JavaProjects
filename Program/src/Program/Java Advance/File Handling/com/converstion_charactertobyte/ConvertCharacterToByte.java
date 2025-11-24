package com.converstion_charactertobyte;

import java.io.FileOutputStream;
import java.io.IOException;


public class ConvertCharacterToByte {
    public static void main(String[] args) throws IOException
    {
        var fos = new FileOutputStream("D:\\new\\Hello.txt");
        
        try(fos) {
            String str = "Akshay";
            byte[] data = str.getBytes();
            fos.write(data);
            System.out.println("Data Stored Successfully!!!" +
                    "");

        }


    }
}
