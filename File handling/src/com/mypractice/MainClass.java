package com.mypractice;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class MainClass {
	public static void main(String[] args) throws IOException {
		
		//1.File class ---> The File class represents a file or directory path.It does not directly read or write file contents.
		File f = new File("data.txt");
		
		//: Create a File
		if (f.createNewFile()) {
			System.out.println("File created successfully!!");
		}else {
			System.out.println("File already existed!");
		}
		
		
		//Important methods of File class:
		System.out.println(f.exists());
		System.out.println(f.getName());
		System.out.println(f.getAbsolutePath());
		System.out.println(f.canRead());
		System.out.println(f.canExecute());
		System.out.println(f.length());
		System.out.println(f.isFile());
		System.out.println(f.isDirectory());
		
		System.out.println(f.mkdir());
		System.out.println(f.delete());
		System.out.println(f.exists());
		
		
		//2. FileWriter – Writing Data into a File
		
		FileWriter fw = new FileWriter("data.txt");

        fw.write("Hello Java!");
        fw.write("\nWelcome to File Handling");
        
        fw.close();
        System.out.println("Data written successfully!!");
        
        //3.. FileReader – Reading Data from a File
        FileReader fr = new FileReader("data.txt");
        
        int ch;
        while((ch = fr.read()) != -1) {
        	System.out.print((char)ch);
        }
		fr.close();
  	}
}
