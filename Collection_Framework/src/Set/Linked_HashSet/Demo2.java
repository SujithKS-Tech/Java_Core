package Set.Linked_HashSet;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Demo2 {
	public static void main(String[] args) {
		LinkedHashSet<Integer> numbers=new LinkedHashSet<Integer>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(10);
		numbers.add(10);
		
		System.out.println("numbers Size:"+numbers.size());
		for(int i:numbers) {
			System.out.println(i);
		}
		LinkedHashSet<String> colors=new LinkedHashSet<String>();
		colors.add("blue");
		colors.add("red");
		colors.add("blue");
		colors.add("green");
		System.out.println("colors Size:"+colors.size());
		for(String s:colors) {
			System.out.println(s);
		}
		LinkedHashSet<Boolean> checks=new LinkedHashSet<Boolean>();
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
