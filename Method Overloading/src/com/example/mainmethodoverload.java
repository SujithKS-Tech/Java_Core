package com.example;

public class mainmethodoverload {
   public static void main(String[] args) {
	   System.out.println("Original main method");
	   main(22);
	   main("Sujith");
   }
   public static void main(int number) {
	   System.out.println("Integer main method:" + number);
	   
   }
   public static void main(String name) {
	   System.out.println("String main method:" + name);
	   
   }
   
   }