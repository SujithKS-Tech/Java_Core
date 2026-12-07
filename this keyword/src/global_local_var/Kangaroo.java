package global_local_var;

public class Kangaroo {
//	global variable

	int height = 5;
	
	void m1() {
//		local variable
		int height = 35;
		System.out.println(height);
		System.out.println(this.height); // this is the keyword which represents current object.
	}

	public static void main(String[] args) {
		Kangaroo k1 = new Kangaroo();
		k1.m1();
		System.out.println();

		Kangaroo k2 = new Kangaroo();
		k2.height = 10;
		k2.m1();
		System.out.println();

		Kangaroo k3 = new Kangaroo();
		k3.m1();
		k3.height = 20;
		System.out.println(k3.height);

	}

}
