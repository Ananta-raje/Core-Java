package com.mypractice.list;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicate {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(66);
		list.add(10);
		list.add(45);
		list.add(22);
		
		list.sort(null);
		System.out.println(list);
		for(int i = 1; i < list.size(); i++) {
			if (list.get(i) == list.get(i - 1)) {
				list.remove(i);
			}
		}
		System.out.println(list);
		
	}
}
