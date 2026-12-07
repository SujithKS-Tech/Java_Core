package treemap;

import java.util.Comparator;

public class sortbyRunsDes implements Comparator<Cricketer>{

	@Override
	public int compare(Cricketer o1, Cricketer o2) {
		return o2.runs - o1.runs;
	}

}
