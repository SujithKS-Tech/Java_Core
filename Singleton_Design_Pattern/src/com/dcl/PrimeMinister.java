package com.dcl;

public class PrimeMinister {
String name="Narendra modi";
int term=3;

private static PrimeMinister pm;

private PrimeMinister() {
	System.out.println("PM elected");
	}

public static PrimeMinister getPMobject() {
	if(pm == null) {
		pm=new PrimeMinister();
	}else {
		System.out.println("Already exists");
	}
	return pm;
}

}
