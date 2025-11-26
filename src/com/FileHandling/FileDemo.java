package com.FileHandling;

import java.io.File;
import java.io.IOException;

public class FileDemo {
    public static void main(String[] args) {

        try{
            File f = new File("myfile.txt");
            if(f.createNewFile()){
                System.out.println("File created");
            }else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
