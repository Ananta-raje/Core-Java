package com.tka;

public class MaximumElement {
	public static void main(String[] args) {
      int num[] = {10, 44, 124, 66};
      
      int max = Integer.MIN_VALUE;
      
      
      for(int i = 0; i < num.length ; i++) {
    	  if (max < num[i]) {
			max = num[i];
		}
      }
      
      
      System.out.println(max);
	}
}
