package com.upcasting;

public class MainClass {
	// Upcasting -- Converting a child class reference into a parent class reference
	// is called Upcasting.

	static class Animal {
		void eat() {
			System.out.println("Animal is eating!!");
		}
	}

	static class Dog extends Animal {
		void bark() {
			System.out.println("Dog is barking!");
		}
	}

	public static void main(String[] args) {
		Animal a = new Dog();
		a.eat();
		// a.bark();//compilation error

	}
}
