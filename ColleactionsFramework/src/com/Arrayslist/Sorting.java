package com.Arrayslist;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;

public class Sorting {
public static void main(String[] args) {
	List<Integer> list = new ArrayList<>();
	
	list.add(2);
	list.add(5);
	list.add(7);
	list.add(3);
	list.add(1);
	list.add(24);
	
	System.out.println(list);
	
	Collections.sort(list);
	System.out.println(list);
	
	
	Collections.reverse(list);
	
	System.out.println(list);
	
	
	
}
}
