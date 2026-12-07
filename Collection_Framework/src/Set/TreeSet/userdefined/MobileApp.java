package Set.TreeSet.userdefined;

import java.util.TreeSet;

public class MobileApp {
public static void main(String[] args) {
	Mobile m1=new Mobile(5,"iphone 15",65000.65);
	Mobile m2=new Mobile(3,"iphone 18",95000.76);
	Mobile m3=new Mobile(1,"iphone 17",85000.87);
	Mobile m4=new Mobile(4,"iphone 16",75000.90);
	Mobile m5=new Mobile(2,"iphone 13",45000.35);
	
	TreeSet<Mobile> ts=new TreeSet<Mobile>();
	ts.add(m1);
	ts.add(m2);
	ts.add(m3);
	ts.add(m4);
	ts.add(m5);
	for(Mobile i : ts) {
	System.out.println(i);
}
}
}
