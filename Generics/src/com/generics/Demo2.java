package com.generics;

public class Demo2 {
	public static void main(String[] args) {

		Pair<Integer, String> p1 = new Pair<>(23, "Aditya");
		
		System.out.println(p1.first + " , " + p1.last);
	}
}

//Generic class
class Pair <T, U> {
	T first;
	U last;
	public Pair(T first, U last) {
		this.first = first;
		this.last = last;
	}
}
