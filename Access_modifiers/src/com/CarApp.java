package com;
//Accessing private class in different class same package
//Not possible
public class CarApp {
	public static void main(String[] args) {
		Car c1=new Car();
		System.out.println(c1.cost);
		c1.start();
	}
}
