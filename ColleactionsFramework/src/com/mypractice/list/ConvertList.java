package com.mypractice.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ConvertList {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(66);
		list.add(10);
		list.add(45);
		list.add(22);
		
		
		int[] result= new int[list.size()];
		
		for(int i = 0; i < list.size(); i++) {
			result[i] = list.get(i);
		}
		System.out.println(Arrays.toString(result));
		
		
	}
}
