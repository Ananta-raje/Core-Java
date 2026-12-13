package com.generics.bounds;

public class Main2 {
	
	//Multiple bounds
	public static void main(String[] args) {
		Fish fish = new Fish();

		Demo<Fish> d1 = new Demo<>(fish);

		d1.display();

	}
}

class Demo<T extends Animal & Swimmable> {

	T obj;

	Demo(T obj) {
		this.obj = obj;
	}

	void display() {

		obj.eat();

		obj.swim();
	}
}

class Animal {

	void eat() {
		System.out.println("Eating...");
	}
}

interface Swimmable {

	void swim();
}

class Fish extends Animal implements Swimmable {

	public void swim() {
		System.out.println("Fish is swimming");
	}
}
