package Generics;

import java.util.ArrayList;

public class Demo {
public static void main(String[] args) {
	ArrayList<Integer> al=new ArrayList<Integer>();
	al.add(30);
	al.add(40);
	al.add(50);
	for(int i:al) {
		System.out.println(i);
	}
	ArrayList<String> courses=new ArrayList<String>();
	courses.add("Java");
	courses.add("Mern");
	courses.add("Python");
	
	for(String s:courses) {
	System.out.println(s);
}
}
}


