package compile_time;

public class App {
	public static void main(String[] args) {
		Myntra m1=new Myntra();
		m1.purchase();
		m1.purchase(5000);
		m1.purchase("Nike");
		m1.purchase("perfume"+2000);
	} 

}
