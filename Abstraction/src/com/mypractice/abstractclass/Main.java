package com.mypractice.abstractclass;

abstract class Animal {

	abstract void sound();

	void eat() {
		System.out.println("Animal is eating!!");
	}

}

class Dog extends Animal {

	@Override
	void sound() {
		System.out.println("Dog is barking");

	}

}

class Cat extends Animal {

	@Override
	void sound() {
		System.out.println("Cats meoewwww");

	}

}

public class Main {
public static void main(String[] args) {
	Dog d = new Dog();
	d.sound();
	d.eat();
	
	Cat c  = new Cat();
	c.sound();//but this method show implementation so we need change the implementation
	c.eat();
	
	Animal a = new Dog();//Parent reference 
	a.sound();//hide implementation
	a.eat();
	
	Animal aa = new Cat();
	aa.sound();
	aa.eat();
	
	
	
	
	
	
	
	
	
}
}
