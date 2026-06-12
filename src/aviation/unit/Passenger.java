package aviation.unit;

public class Passenger implements Observer {
	private String name;

	public Passenger(String name) {
		this.name = name;
	}

	@Override
	public void update(String message) {
		System.out.println("Dear passenger, "+ name + ": \n" + message);
		System.out.println();
	}
}

