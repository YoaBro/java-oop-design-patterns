package aviation.unit;

import java.time.LocalDateTime;

public class FlightChangeController {
	private Flight flight;
	private ObservableFlight observableFlight;

	public FlightChangeController(Flight flight, ObservableFlight observableFlight) {
		this.flight = flight;
		this.observableFlight = observableFlight;
	}

	// Method to update departure time and notify observers
	public void updateDepartureTime(LocalDateTime newDepartureTime) {
		// Set the new departure time on the flight object
		flight.setDepartureTime(newDepartureTime);

		// Notify observers through the ObservableFlight instance
		observableFlight.notifyObservers("Departure time of flight " + flight.getFlightNumber() + " has been *changed*.\nDepurture time is now: \n" + newDepartureTime); 
	}

	// Method to update price and notify observers
	public void updatePrice(double newPrice) {
		// Set the new price on the flight object
		flight.setPrice(newPrice);

		// Notify observers through the ObservableFlight instance
		observableFlight.notifyObservers("Price of flight " + flight.getFlightNumber() + " has *changed*.\nPrice is now: \n" + newPrice);
	}
}
