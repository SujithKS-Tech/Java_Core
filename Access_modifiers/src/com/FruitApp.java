package com;
//Accessing protected members in the different class same package
public class FruitApp {
	public static void main(String[] args) {
		Fruit f1=new Fruit();
		System.out.println(f1.price);
		f1.ripe();
	}
}
