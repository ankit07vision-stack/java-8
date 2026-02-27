package com.java8;

interface A{
	default void sayHello() {
		System.out.println("Hello from A");
	}
}

interface B {
	default void sayHello() {
		System.out.println("Hello from B");
	}
}

public class MultipleInheritance implements A,B {
	
	
	@Override
	public void sayHello(){
		A.super.sayHello();
		B.super.sayHello();
		System.out.println("Hello from my side");
	}

	public static void main(String[] args) {
		MultipleInheritance c = new MultipleInheritance();
//		c.sayHellio();      // not run b/c compiler gets confused which interface method to call 
	  // so we have to override method of inteface in our class and then we call itusing super keyword
		
		c.sayHello();

	}
}
