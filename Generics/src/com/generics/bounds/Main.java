package com.generics.bounds;

public class Main {
	public static void main(String[] args) {
		Box<Integer> b1 = new Box<>(100);
		

		Box<Double> b2 = new Box<>(45.4);
		
		//Box<String> b3 = new Box<>("Hello");//Compile time error -- Because String does not extend Number.
		
		
		System.out.println(b1.getDoubleValue());
		System.out.println(b2.getDoubleValue());
	}

}

class Box<T extends Number> {
	T value;

	Box(T value) {
		this.value = value;
	}

	public double getDoubleValue() {
		return value.doubleValue();

	}
}
