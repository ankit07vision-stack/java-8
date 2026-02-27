package com.lambda;

public class Main {

	public static void main(String[] args) {
//		Employee obj = new SoftwareEnginner();
//		System.out.println(obj.getName());
		
//		 updar jo likha hai hum use lambda expression se easily likh sakte hai 
//    note: functional expression act as datatype for lambda expression
		
		Employee emp = () -> "Software Enginner";     // ab hum softwarEngineer class remove lr skthai 
		System.out.println(emp.getName());            // b/c wo implement hi kr rha tha Employee inferface ko aur hmne bina  
													// uske hi implement kr diya

	}

}
