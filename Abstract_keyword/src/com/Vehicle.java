package com;

abstract public class Vehicle {
	void start() {
		System.out.println("Vehicle is starting");
	}
	void stop() {
		System.out.println("Vehicle is Stopping");
	}
	abstract void chargebattery();
	
}

