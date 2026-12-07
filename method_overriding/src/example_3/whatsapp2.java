package example_3;

public class whatsapp2 extends whatsapp1 {
	@Override
	void message() {
		super.message();
		System.out.println("Double tick is supported");
		
	}
	void call() {
		System.out.println("Audio call supported");
	}

}
