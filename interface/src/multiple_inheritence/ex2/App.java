package multiple_inheritence.ex2;

public class App {
	public static void main(String[] args) {
		Father f=new Son();
		f.instruct();
		
		Mom m=new Son();
		m.instruct();
		
	}

}
