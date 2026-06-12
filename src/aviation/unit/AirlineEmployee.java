package aviation.unit;

public class AirlineEmployee implements Observer {
	private String employeeID;

	public AirlineEmployee(String employeeID) {
		this.employeeID = employeeID;
	}

	@Override
	public void update(String message) {
		System.out.println("Dear employee, " + employeeID + ": \n" + message);
		System.out.println();
	}
}
