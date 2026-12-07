package com.multiple.example;

public class App {
	public static void main(String[] args) {
		Mobile m1=new Mobile("Iphone 15");
		m1.poweron();
		m1.clickphotos(48);
		m1.playmusic("Dolby Atmos");
		m1.poweroff();
		System.out.println();
		Mobile m2=new Mobile("Samsung s25");
		m2.poweron();
		m2.clickphotos(200);
		m2.playmusic("JBL audio");
		m2.poweroff();
	}

}
