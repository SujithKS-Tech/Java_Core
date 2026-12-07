package com.example2;

public class RestaurantApp {

	public static void main(String[] args) {
		Restaurant res = new Restaurant();
		res.order();
		res.order(2);
		res.order(1, 2);
		res.order(1, 1, 1);
	}

}
