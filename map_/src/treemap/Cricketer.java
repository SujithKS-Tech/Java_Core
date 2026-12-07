package treemap;

public class Cricketer implements Comparable<Cricketer>{
	
		int jerseyNo;
		String name; //Custom sorting - Ascending
		int runs;    //Custom sorting - Descending
		
		public Cricketer(int jerseyNo, String name, int runs) {
			this.jerseyNo = jerseyNo;
			this.name = name;
			this.runs = runs;
		}
		
		@Override
		public String toString() {
			return jerseyNo + " " + name + " " + runs;
		}

		@Override
		public int compareTo(Cricketer anotherCricketer) {
			return this.jerseyNo - anotherCricketer.jerseyNo;
		}
		
		
	

}
