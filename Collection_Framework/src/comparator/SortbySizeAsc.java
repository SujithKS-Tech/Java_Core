package comparator;

import java.util.Comparator;

public class SortbySizeAsc implements Comparator<Shoes>{
	
	@Override
	public int compare(Shoes newElement, Shoes existingElement) {
		return newElement.size.compareTo(existingElement.size);
	}

}
