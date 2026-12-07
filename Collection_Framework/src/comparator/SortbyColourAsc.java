package comparator;

import java.util.Comparator;

public class SortbyColourAsc implements Comparator<Shoes>{
	
	@Override
	public int compare(Shoes newElement, Shoes existingElement) {
		return newElement.color.compareTo(existingElement.color);
	}

}
