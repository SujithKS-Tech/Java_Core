package com;
//Accessing public members from the different class of same package
public class StudentApp {
	public static void main(String[] args) {
		 Student s1= new Student();
		 System.out.println(s1.age);
		 s1.learn();
	 }
	}


