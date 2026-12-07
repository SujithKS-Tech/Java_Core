package com.dcl;

public class String_Methods {
public static void main(String[] args) {
	String s1="Software Developer";
	String s2="software developer";
	
	System.out.println(s1.length());
	System.out.println("--------------------");
	System.out.println(s1.toUpperCase());
	System.out.println(s1.toLowerCase());
	System.out.println("--------------------");
	System.out.println(s1.charAt(3));
	System.out.println("--------------------");
	System.out.println(s1.indexOf("e"));
	System.out.println(s1.lastIndexOf("e"));
	System.out.println("--------------------");
	System.out.println(s1.startsWith("Soft"));
	System.out.println(s1.startsWith("soft"));
	System.out.println("--------------------");
	System.out.println(s1.endsWith("Developer"));
	System.out.println(s1.endsWith("seveloper"));
	System.out.println("--------------------");
	System.out.println(s1.contains("Dev"));
	System.out.println(s1.contains(" "));
	System.out.println("--------------------");
	System.out.println(s1.concat("At DCL"));
	System.out.println("--------------------");
	System.out.println(s1.equals(s2));
	System.out.println(s1.equalsIgnoreCase(s2));
	System.out.println("--------------------");
	System.out.println(s1.substring(4));
	System.out.println(s1.substring(4,12));
	System.out.println("--------------------");
}
}
