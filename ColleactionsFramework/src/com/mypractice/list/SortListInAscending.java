package com.mypractice.list;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortListInAscending {
	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(66);
		list.add(30);
		list.add(45);
		list.add(22);
		
		//Collection.sort()
		 list.sort(null);//Acending order
		 
		
		System.out.println(list);
		
		list.sort(Comparator.reverseOrder());
		System.out.println(list);
	}
}
