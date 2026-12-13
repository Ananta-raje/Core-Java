package com.wildcards;

import java.util.ArrayList;
import java.util.List;

public class Main1 {
	public static void main(String[] args) {
//Invariant generics
//		Animal a = new Dog(); //ek dog ek animal mai convert kiya ja skta hai
//		a.eat();
//		a.walk();
//		// a.bark(); //error

//		List<Dog> dog = new ArrayList<>(); 
//		List<Animal> animals = dog;//error --> List of dog ko animal mai store nhi kr skte

		//Array are covariant - allow krta hai
		Dog[] dog = new Dog[10];

		Animal[] animal = dog;

		animal[0] = new Dog();
		animal[1] = new Dog();
		animal[2] = new Dog();

		// animal[0] = new Animal();

		for (Animal animal2 : animal) {
			if (animal2 == null) {
				continue;
			}
			animal2.eat();
		}

	}
}

class Animal {

	void eat() {
		System.out.println("Eating");
	}

	void walk() {
		System.out.println("Walking");
	}
}

class Dog extends Animal {
	void bark() {
		System.out.println("Barking");
	}
}