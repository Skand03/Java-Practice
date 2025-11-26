package com.FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {
        try{
            FileWriter fw = new FileWriter("myfile.txt");
            fw.write("Hello World /n this is my first time to write anything inside the file. ");
            fw.write("Currently i am learning java. ");
            fw.close();
            System.out.println("Data written successfully.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
