package treemap;

import java.util.Comparator;

public class sortbyNameAsc implements Comparator<Cricketer> {


	@Override
	public int compare(Cricketer o1, Cricketer o2) {
		return o1.name.compareTo(o2.name);
	}

}
