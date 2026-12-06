package com.mypractice;

public class FrequencyOfAnElement {
	
	public static void findFrequency(int arr[]) {
		boolean isVisited[] = new boolean[arr.length];
		
		for(int i = 0; i < arr.length; i++) {
			if (isVisited[i]) {
				continue;
			}
			int count = 1;
			for(int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					     count++;
					     isVisited[j] = true;
						
				}
			}
			System.out.println(arr[i] + " Occurs " + count + "times");
			
		}
	}
public static void main(String[] args) {
	int arr [] =  {1, 2, 2, 3, 1, 4, 2};
	findFrequency(arr);
}
}
