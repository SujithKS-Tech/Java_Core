package comparator;

import java.util.Comparator;

public class SortByPriceDesc implements Comparator<Shoes> {
	@Override
	public int compare(Shoes newElement, Shoes existingElement) {
		return existingElement.price.compareTo(newElement.price);
	}

}
