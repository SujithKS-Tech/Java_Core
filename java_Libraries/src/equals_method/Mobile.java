package equals_method;

public class Mobile {
	String model;
    String brand;
    int price;

    public Mobile(String model, String brand, int price) {
        this.model = model;
        this.brand = brand;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Mobile) {
            Mobile m = (Mobile) obj;
            return this.model == m.model &&
                   this.brand == m.brand &&
                   this.price == m.price;
        }
        return false;
    }
    public static void main(String[] args) {
		Mobile m1=new Mobile("iphone","15",65000);
		Mobile m2=new Mobile("samsung","s25",95000);
		Mobile m3=m2;
		
		System.out.println(m1==m2);
		System.out.println(m2==m3);
		System.out.println(m1==m3);
		
		System.out.println("---------------------------");
		System.out.println(m1.equals(m2));
		System.out.println(m2.equals(m3));
		System.out.println(m1.equals(m3));
		
	}
}
