package List.vector;


import java.util.Vector;

public class Demo {
public static void main(String[] args) {
	Vector<Integer> v=new Vector<Integer>(6,5);
	System.out.println("Initial CApacity:"+v.capacity());
	v.add(10);
	v.add(20);
	v.add(30);
	v.add(40);
	v.add(50);
	v.add(60);
	v.add(10);
	v.add(10);
	System.out.println(v);
	System.out.println("Incremental Capacity:"+ v.capacity());
	System.out.println("size:"+ v.size());
	
}
}
