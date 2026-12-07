package com.example2;

public class Restaurant {

	int burgerPrice = 150;
	int friesPrice = 75;
	int cokePrice = 35;

	void order() {
		int bill = 100;
		System.out.println("*****BILL*****");
		System.out.println("Deal of the day ordered");
		System.out.println("Total: " + bill);
		System.out.println("---------------");
	}


	void order(int burgerQty) {
		System.out.println("---------------");
		int bill = burgerPrice * burgerQty;
		System.out.println("Total Burger Odered :" + burgerQty);
		System.out.println("Total Bill :" + bill);
		System.out.println("---------------");
	}

	void order(int burgerQty, int friesQty) {
		System.out.println("---------------");
		int bill = (burgerQty * burgerPrice) + (friesQty * friesPrice);
		System.out.println("Total Burger Ordered:" + burgerQty);
		System.out.println("Total Fries Ordered :" + friesQty);
		System.out.println("Total :" + bill);
		System.out.println("---------------");
	}

	void order(int burgerQty, int friesQty, int cokeQty) {
		System.out.println("---------------");
		int bill = (burgerPrice * burgerQty) + (friesPrice * friesQty) + (cokePrice * cokeQty);
		System.out.println("Total burger Ordered :" + burgerQty);
		System.out.println("Total fries Ordered :" + friesQty);
		System.out.println("Total coke Ordered :" + cokeQty);
		System.out.println("Total :" + bill);
		System.out.println("---------------");
	}

}
