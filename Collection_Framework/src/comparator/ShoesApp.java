package comparator;

import java.util.TreeSet;

public class ShoesApp {
	public static void main(String[] args) {
		Shoes s1 = new Shoes("Nike", "Black", 9, 50000);
		Shoes s2 = new Shoes("Woodland", "White", 10, 24000);
		Shoes s3 = new Shoes("Puma", "Blue", 8, 73000);
		Shoes s4 = new Shoes("Adidas", "Green", 9, 32300);
		Shoes s5 = new Shoes("Gucci", "Red", 7, 49000);

		SortbyColourAsc sbca = new SortbyColourAsc();
		SortbySizeAsc sbsa = new SortbySizeAsc();
		SortByPriceDesc sbpd = new SortByPriceDesc();

		TreeSet<Shoes> ts = new TreeSet<Shoes>(sbpd);

		ts.add(s5);
		ts.add(s2);
		ts.add(s4);
		ts.add(s1);
		ts.add(s3);

		for (Shoes s : ts) {
			System.out.println(s);
		}
		

	}
}
