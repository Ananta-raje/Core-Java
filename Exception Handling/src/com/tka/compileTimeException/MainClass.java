package com.tka.compileTimeException;//checked exception

import java.io.FileNotFoundException;
import java.io.FileReader;

public class MainClass {
	public static void main(String[] args) throws FileNotFoundException {

		//Handle using try - catcg block
		try {
			FileReader fr = new FileReader("test.txt");
		} catch (FileNotFoundException e) {
			System.out.println("File not found exception");
		}
		
		//Decalre or mark using throws keyword
//		FileReader fr = new FileReader("test.txt");
		
		
	}
}
