package hybrid;

public class Runner {
	public static void main(String[] args) {
	Iphone ip = new Iphone();
	ip.brand="iphone";
	ip.model="duo";
	ip.price=300000;
	ip.details();
	ip.call();
	ip.message();
	ip.photography();
	ip.durable();
	
	System.out.println();
	
	Android ad = new Android();
	ad.brand="honour";
	ad.model="10 pro";
	ad.price=70000;
	ad.details();
	ad.call();
	ad.message();
	ad.gaming();
	ad.multitasking();
	
	
}
}
