package com;

public class Student {
	static int age=22;
	
	static void learn() {
		System.out.println("learning java");
		age=23;
	}
	
	public static void main(String[] args) {
		System.out.println(Student.age);
		Student.learn();
		System.out.println(Student.age);
	}

}
