package com;

public class DclStudents {

	/*
	 * individual copies of the below properties given to all the students 
	 * non static variable
	 */
	int id;
	String name;
	String email;
	int age;

	/*
	 * shared properties among all the students static variables
	 */
	static String institute;
	static String CEO;

	public static void main(String[] args) {

		DclStudents.CEO = "Shishira bhat";
		DclStudents.institute = "Dhee coding lab";

		DclStudents dcl = new DclStudents();
		dcl.id = 101;
		dcl.name = "sujith";
		dcl.email = "sujith@gmail.com";
		dcl.age = 22;
		System.out.println(dcl.id);
		System.out.println(dcl.name);
		System.out.println(dcl.email);
		System.out.println(dcl.age);

		System.out.println(DclStudents.institute);
		System.out.println(DclStudents.CEO);

		
	}

}
