package com.tka.throws_Keyword;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
	
	static void readFile() throws FileNotFoundException {
		FileReader fr = new FileReader("text.txt");
	}
	public static void main(String[] args) {
		try {
			readFile();
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
