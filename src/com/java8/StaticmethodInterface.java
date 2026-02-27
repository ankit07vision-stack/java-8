package com.java8;

interface I{
	static void sayHello() {
		System.out.println("Hello from A");
	}
	
	default void sayBye() {
		System.out.println("Bye from A");

	}
}

public class StaticmethodInterface implements I {
	public static void main(String[] args) {
		StaticmethodInterface obj = new StaticmethodInterface();
//		obj.sayHello();                     // not allowed
//		StaticmethodInterface.sayHello();   // not allowed
		I.sayHello();                      // only this allowed using interface name 
		obj.sayBye();                         // dafault can be called using object
		
	}

}
