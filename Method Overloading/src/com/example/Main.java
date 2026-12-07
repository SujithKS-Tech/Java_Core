package com.example;

public class Main {
	public static void main(String name) {
		System.out.println("name:"+name);
	}

	public static void main(int age) {
		System.out.println("age:"+age);

	}
	public static void main(String[] args) {
		System.out.println("this is the main method ");
		main(12);
		main("sujith");

	}
}
