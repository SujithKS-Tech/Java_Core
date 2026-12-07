package Set.hashset;

import java.util.HashSet;

public class Student_App {
	public static void main(String[] args) {
        HashSet<Students> hs = new HashSet<Students>();

        Students s1 = new Students(1, "virat", 23);
        Students s2 = new Students(1, "virat", 23);
        Students s3 = new Students(1, "virat", 23);
        Students s4 = new Students(1, "virat", 23);
        Students s5 = new Students(1, "virat", 23);

        hs.add(s1);
        hs.add(s2);
        hs.add(s3);
        hs.add(s4);
        hs.add(s5);
        
        System.out.println(hs);
    
        System.out.println("Size:"+hs.size());
       
	}
}
