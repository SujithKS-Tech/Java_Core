package iterator.list_iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Demo1 {
	public static void main(String[] args) {
		
		List<Integer> nums = new ArrayList<Integer>();
		
		nums.add(10);
		nums.add(20);
		nums.add(30);
		nums.add(40);
		nums.add(50);
		
//		Forward Direction
		ListIterator<Integer> lItr = nums.listIterator();
		
		while(lItr.hasNext()) {
			System.out.println(lItr.next());
		}
		System.out.println();
		
//		Backward Direction
		ListIterator<Integer> backwardlItr = nums.listIterator(nums.size());	
		
		while(backwardlItr.hasPrevious()) {
			//System.out.println(backwardlItr.previous());
			int e = backwardlItr.previous();
			if(e==40 || e==20) {
				backwardlItr.remove();
			}
		}
		System.out.println(nums);
	}
}
