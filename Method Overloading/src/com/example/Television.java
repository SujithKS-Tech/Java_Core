package com.example;

public class Television {

	public void display() {
		System.out.println("switching on the tv");
	}

	public void display(int screensize) {
		System.out.println("screen size is: " + screensize);
	}

	public void display(double cost) {
		System.out.println("TV cost: " + cost);
	}

	public void display(int channelNo, String channel) {
		System.out.println("Channel number is: " + channelNo + " for " + channel);
	}

	public void display(String showName, int showTime) {
		System.out.println(showName + " will be started at " + showTime);

	}

}
