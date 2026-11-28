package com.downcasting;

public class DownCasting {
//Downcasting: Converting a parent class reference back into a child class reference is called Downcasting.

	static class Animal {
		void eat() {
			System.out.println("Animal is eating");
		}
	}

	static class Dog extends Animal {
		void bark() {
			System.out.println("Dog is barking");
		}
	}

	public static void main(String[] args) {
		Animal a = new Animal();

		Dog d = (Dog) a;// This compiles, but produces: ClassCastException

		d.eat();

	}
}
 