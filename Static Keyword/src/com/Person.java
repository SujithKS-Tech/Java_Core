package com;

/* 
 * Demonstration of static properties are shared properties among all objects, 
 * changes made to static variable age by p1 object is visible to p2 and p3 as well 
 */

public class Person {

	static int age = 22;
	static
	{
	System.out.println(age);
	}
	public static void main(String[] args) {

		Person p1 = new Person();
		System.out.println(p1.age);
		p1.age = 35;
		System.out.println(p1.age);

		Person p2 = new Person();
		System.out.println(p2.age);

		Person p3 = new Person();
		System.out.println(p3.age);
		
		System.out.println(age);
	}

}
