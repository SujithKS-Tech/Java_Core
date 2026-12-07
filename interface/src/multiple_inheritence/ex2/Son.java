package multiple_inheritence.ex2;

public class Son implements Father,Mom {

	@Override
	public void instruct() {
		System.out.println("I will study,then go play");
	}
}

