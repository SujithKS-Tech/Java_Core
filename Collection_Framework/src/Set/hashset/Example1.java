package Set.hashset;

import java.util.HashSet;

public class Example1 {
public static void main(String[] args) {
	HashSet hs=new HashSet();
	hs.add(10);
	hs.add("java");
	hs.add(false);
	hs.add(23.1);
	hs.add(null);
	hs.add(10);//duplicate value
	hs.add("java");//duplicate value
	hs.add(null);//duplicate value
	
	//Bucket selection for 10
	int hashCode=Integer.valueOf(10).hashCode();
	System.out.println(hashCode);
	
	int bucketNo=hashCode % 16;
	System.out.println(bucketNo);
	
	//Bucket selection for java
	int hashCode1=String.valueOf("java").hashCode();
	System.out.println(hashCode1);
	int javabucketNo="java".hashCode() % 16;
	System.out.println( javabucketNo);
	
	System.out.println("size:"+hs.size());
	System.out.println("Elements in hashset:"+hs);
	
	
	
}
}
