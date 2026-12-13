package com.wildcards;

import java.util.ArrayList;
import java.util.List;

public class Main2 {
	
//	 static void fun(List<T extends Animal> values) {
//		for(Animal a: values) {
//			a.eat();
//		}
//	}
	
	public static void main(String[] args) {
		List<Dog> dogs = new ArrayList<>();
		
		dogs.add(new Dog());
		dogs.add(new Dog());
		
		//fun(dogs);
	}

	
}

