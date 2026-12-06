package com.tka;

public class FindDuplicates {
	public static void main(String[] args) {
		
    int num[] = {3, 5, 2, 3, 7, 8};
    
    int dup = 0;
    for(int i = 0; i < num.length; i++) {
    	for(int j = i + 1; j < num.length; j++) {
    		if (num[i] == num[j]) {
				dup = num[i];
			}
    	}
    }
    
    System.out.println(dup);
    
	}
}
