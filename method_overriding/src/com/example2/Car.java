package com.example2;

public class Car extends Vehicle{
	@Override
	void start() {
		System.out.println("Car is starting");
		stop();
		super.start();
	}
	void stop() {
		System.out.println("car is stopping");
	}

}
