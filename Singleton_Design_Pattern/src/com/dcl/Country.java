package com.dcl;

public class Country {
	public static void main(String[] args) {
		PrimeMinister pm=PrimeMinister.getPMobject();
		System.out.println("The elected PrimeMinister is:"+pm.name);
		System.out.println("Currently Serving his:"+pm.term+"rd term");
	}

}
