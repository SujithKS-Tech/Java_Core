package ArrayList;

import java.util.ArrayList;

public class List_methods {
public static void main(String[] args) {
	ArrayList Al=new ArrayList();
	Al.add(10);
	Al.add(20);	
	Al.add(30);	
	Al.add(40);	
	Al.add(50);
	System.out.println("-----------------------------------------------");
	System.out.println("Elements are : "+Al);
	ArrayList A=new ArrayList();
	A.add(60);
	A.add(70);
	A.add(80);
    Al.addAll(A);
    System.out.println("-------------------------------------------------");
    System.out.println("Merged array List : "+Al);
    Al.set(3, 100);
    System.out.println("---------------------------------------------------");
    System.out.println("Modified array : "+Al);
    Al.remove(5);
    System.out.println("-------------------------------------------------");
    System.out.println("Removed from the arraylist : "+Al);
    System.out.println("----------------------------------------------------");
    System.out.println("Getting the element using index : "+Al.get(4));
    System.out.println("--------------------------------------------------");
    System.out.println("Elements are : "+Al);
    System.out.println("---------------------------------------------------");
    System.out.println(Al.isEmpty());
    System.out.println("---------------------------------------------------------");
    System.out.println("Getting the index position  using element : "+Al.indexOf(70));	
}
}
