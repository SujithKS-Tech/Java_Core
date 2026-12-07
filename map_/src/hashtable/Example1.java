package hashtable;

import java.util.Hashtable;

public class Example1 {
	public static void main(String[] args) {
		
		Hashtable ht = new Hashtable();
		
		ht.put("JDBC", 401);
		ht.put(23.45, false);
		ht.put('D', 401);
		// ht.put(10, null); // Null value not allowed
//		ht.put(null, 50);  // Null key not allowed
		
		System.out.println("Size : " + ht.size());
		System.out.println(ht);
	}

}
