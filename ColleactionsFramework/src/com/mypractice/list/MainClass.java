package com.mypractice.list;

import java.util.*;

public class MainClass {

	public static boolean isExists(List<Integer> list, int el) {

		for (Integer i : list) {
			
			if (i == el) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
	

		System.out.println(list);

		// Add at index
		list.add(2, 25);
		System.out.println(list);
		
		//Update
		list.set(2, 30);
		System.out.println(list);

//		// remove
//		list.remove(2);
//		System.out.println(list);
//
//		// Find size
//		System.out.println("The size of the list is: " + list.size());
//		System.out.println("The first element is: " + list.getFirst());
//		System.out.println("The last element is: " + list.getLast());
//		
//		
//		//Check element exist or not
//		int el = 10;
//		
//		System.out.println(isExists(list,el));
//		
//		//write a program to iterate over a list using a foreach loop
//		
//		for (Integer i : list) {
//			System.out.println(i);
//		}
		
		

	}
}
