package treemap;

import java.util.Set;
import java.util.TreeMap;

public class IPL_Players {
	
	public static void main(String[] args) {
		
		Cricketer c1 = new Cricketer(18, "Virat", 9150);
		Cricketer c2 = new Cricketer(45, "Rohit", 6500);
		Cricketer c3 = new Cricketer(33, "Hardik", 3200);
		Cricketer c4 = new Cricketer(17, "ABD", 5450);
		Cricketer c5 = new Cricketer(1, "Rahul", 5250);

		sortbyNameAsc sortbyname = new sortbyNameAsc();
		sortbyRunsDes sortbyruns = new sortbyRunsDes();
		
		TreeMap<Cricketer, String> tm = new TreeMap<Cricketer, String>(sortbyruns);

		
//		TreeMap<Cricketer, String> tm = new TreeMap<Cricketer, String>(sortbyname);

//		TreeMap<Cricketer, String> tm = new TreeMap<Cricketer, String>();
		
		tm.put(c1, "RCB");
		tm.put(c2, "MI");
		tm.put(c3, "PBKS");
		tm.put(c4, "RCB");
		tm.put(c5, "DC");
		
		System.out.println("SIze : " + tm.size());
		Set<Cricketer> keys= tm.keySet();
		for(Cricketer c : keys) {
			System.out.println(c + " ---> " + tm.get(c));
		}

	}

}
