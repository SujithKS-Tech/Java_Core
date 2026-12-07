package Set.hashset;

import java.util.HashSet;

public class Example2 {
public static void main(String[] args) {
	HashSet<Integer> numbers=new HashSet<Integer>();
	numbers.add(10);
	numbers.add(20);
	numbers.add(30);
	numbers.add(10);
	numbers.add(10);
	
	System.out.println("numbers Size:"+numbers.size());
	for(int i:numbers) {
		System.out.println(i);
	}
	HashSet<String> colors=new HashSet<String>();
	colors.add("blue");
	colors.add("red");
	colors.add("blue");
	colors.add("green");
	System.out.println("colors Size:"+colors.size());
	for(String s:colors) {
		System.out.println(s);
	}
	HashSet<Boolean> checks=new HashSet<Boolean>();
	checks.add(true);
	checks.add(false);
	checks.add(true);
	checks.add(false);
	System.out.println("checks  Size:"+checks.size());
	for(boolean b:checks) {
		System.out.println(b);
	}
	
	
	
	
	
}
}
