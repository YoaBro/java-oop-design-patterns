package aviation.unit;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**Leaf**/
public class Flight implements AirlineComponent{
	//Flight data
	private String flightNumber;
	private String destination;
	private double price;
	private LocalDateTime departureTime;
	private Duration duration;

	//constructor
	public Flight(String flightNumber, String destination, double price, LocalDateTime departureTime, Duration duration) {
		//Initialise flight details
		this.flightNumber = flightNumber;
		this.destination = destination;
		this.price = price;
		this.departureTime = departureTime;
		this.duration = duration;
	}


	/**
	 * Flight implements AirlineComponent.
	 * Flight is a leaf in the Composite Pattern.
	 **/

	//Displays information about the flight
	@Override
	public void displayInfo(int level) {
		// Create an indentation string based on the current level of hierarchy
		String indentation = "    ".repeat(level);
		System.out.println(indentation + "Flight Number: " + flightNumber + ", Destination: " + destination + ", Price: $" + price + ", Departure Time: " + departureTime + ", Duration Time: " + duration);
	}	

	//Unsupported operations as *flights can't* have sub-components
	@Override
	public void addComponent(AirlineComponent component) {
		throw new UnsupportedOperationException("Flight does not support adding components.");
	}
	@Override
	public void removeComponent(AirlineComponent component) {
		throw new UnsupportedOperationException("Flight does not support removing components.");
	}
	@Override
	public AirlineComponent getComponent(int index) {
		throw new UnsupportedOperationException("Flight does not support getting components.");
	}
	@Override
	public List<AirlineComponent> getList() {
		throw new UnsupportedOperationException("Flight does not support getting List");
	}


	/**methods to support flight search strategy**/
	//getters
	public String getFlightNumber() {
		return flightNumber;
	}

	public String getDestiantion() {
		return destination;
	}

	public double getPrice() {
		return price;
	}

	public LocalDateTime getDepartureTime() {
		return departureTime;
	}

	public Duration getDuration() {
		return duration;
	}

	//setters
	public void setFlightNumber(String flightNumber) {
		this.flightNumber = new String(flightNumber);
	}

	public void setDestination(String destination) {
		this.destination = new String(destination);
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = LocalDateTime.from(departureTime);
	}

	public void setDuration(Duration duration) {
		this.duration = Duration.from(duration);
	}



}
