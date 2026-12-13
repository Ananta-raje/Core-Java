package com.generics;

public class Demo {
	public static void main(String[] args) {
    Box<Integer> box1 = new Box<Integer>(10);
    Box<String> box2= new Box<>("Hello");
    Box<Boolean> box3 = new Box<>(false);//Type Argument
    
    System.out.println(box1.getValue() + 5);
    System.out.println(box2.getValue() + 5);
    System.out.println(box3.getValue() );
    
	}
}

//Generic class
//General purpose class
class Box<T> {//Type parameter 

	private T value;

	Box(T value) {
		this.value = value;
	}

	public T getValue() {
		return this.value;
	}

	public void setValue(T value) {
		this.value = value;
	}
}
