package com.mypractice.list;

import java.util.ArrayList;
import java.util.List;

public class ReverseList {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(66);
		list.add(10);
		list.add(45);
		list.add(22);
		
		
		for(int i = list.size() - 1; i >= 0; i--) {
			System.out.println(list.get(i));
		}
	}
}
