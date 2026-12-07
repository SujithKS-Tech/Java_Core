package com.dcl;

public class AadharCard {
private static AadharCard ac;
private AadharCard() {
	System.out.println("Adhar object Created");	
}
public static void getObj() {
	if(ac == null) {
		ac = new AadharCard();
	}else {
		System.out.println("Already Exists");
	}
}
}
