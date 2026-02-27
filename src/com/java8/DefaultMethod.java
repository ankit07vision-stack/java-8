package com.java8;

interface Parent {
    
    default void sayHello() {
        System.out.println("Hello");
    }
}

class Child implements Parent {
    
	// we can override sayHello also
	@Override
	public void sayHello() {
		System.out.println("child say Hello");
	}
	
}

public class DefaultMethod {

	public static void main(String[] args) {
		Child c = new Child();
		c.sayHello();

	}

}
