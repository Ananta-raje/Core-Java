package com.tcs;

public class FindSumOfEvenAndOdd {
	
	public static void caaluculateSum(int [] marks) {
		int evenSum = 0;
		int oddSum = 0;
		
		for(int i = 0; i < marks.length; i++) {
			if (i % 2 == 0) {
				evenSum += marks[i];
			}else {
				oddSum += marks[i];
			}
		}
		
		System.out.println("Even Index Sum: "+ evenSum);
		System.out.println("Odd Index Sum: "+ oddSum);
	}
	public static void main(String[] args) {
     int[] marks = {25};
     
     caaluculateSum(marks);
	}
}
