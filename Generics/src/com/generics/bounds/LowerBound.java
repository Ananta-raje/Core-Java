package com.generics.bounds;

import java.util.ArrayList;
import java.util.List;

public class LowerBound {

	public static void addNumbers(List<? super Integer> list) {

		list.add(10);
		list.add(20);
		list.add(30);

	}

	public static void main(String[] args) {

		List<Integer> list1 = new ArrayList<>();
		List<Number> list2 = new ArrayList<>();
		List<Object> list3 = new ArrayList<>();

		addNumbers(list1);
		addNumbers(list2);
		addNumbers(list3);

		System.out.println(list1);
		System.out.println(list2);
		System.out.println(list3);
	}
}
