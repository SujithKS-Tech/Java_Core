package com.example;

public class Demo2 {
public static void main(String[] args) {
	//Array declaration and Creation together
	double[] heights=new double[4];
	heights[0]=4.5;
	heights[1]=4.9;
	heights[2]=5.5;
	heights[3]=5.7;
	
	System.out.println("Size:"+heights.length);//4
	for(int i=0; i<heights.length;i++) {
		System.out.println(heights[i]);
		
	}
}
}
