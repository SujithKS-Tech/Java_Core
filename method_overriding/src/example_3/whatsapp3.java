package example_3;

public class whatsapp3 extends whatsapp2 {
	@Override
	void message() {
		super.message();
		System.out.println("Blue tick is supported");
		
	}
	@Override
	void call() {
		super.call();
		System.out.println("Video call supported");
		
	}
    void Status() {
    	System.out.println("Status upload supported");
    }
}
