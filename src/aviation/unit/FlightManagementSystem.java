package aviation.unit;

import java.time.Duration;
import java.time.LocalDateTime;

public class FlightManagementSystem {

	public static void main(String[] args) {

		/**Airline hierarchy**/
		// Create an airline with a name
		Airline airline = new Airline("Airline A");
		Airline airline2 = new Airline("Airline B");

		// Create a sub-airline
		Airline subAirline = new Airline("Sub-Airline A1");

		// Add the sub-airline to the main airline
		airline.addComponent(subAirline);

		//Create flights with specific details
		Flight flight1 = new Flight("FL123", "New York", 300.00, LocalDateTime.now().plusDays(1), Duration.ofHours(12));
		Flight flight2 = new Flight("FL456", "Los Angeles", 350.00, LocalDateTime.now().plusDays(2), Duration.ofHours(14));
		Flight flight3 = new Flight("FL679", "Teheran", 42.00, LocalDateTime.now().plusDays(4), Duration.ofHours(9));

		// Add the flight to the sub-airline
		subAirline.addComponent(flight1);

		// Add another flight directly to the main airline
		airline.addComponent(flight2);
		airline.addComponent(airline2);
		airline.addComponent(flight3);
		airline2.addComponent(flight3);
		// Display information about the entire airline hierarchy
		airline.displayInfo(0); // Start with level 0 (no indentation) for the main airline
		System.out.println();

		//display only sub airline B
		airline2.displayInfo(0);
		System.out.println();

		/**Search flights**/
		//Create the FlightSearchContext
		FlightSearchContext searchContext = new FlightSearchContext();

		searchContext.setStrategy(new SearchByPrice());//Set and use search by price
		searchContext.printS(airline);//print flight by selected orders
		System.out.println();

		searchContext.setStrategy(new SearchByDepartureTime());//Set and use search by departure time
		searchContext.printS(airline2);//print flight by selected orders
		System.out.println();

		searchContext.setStrategy(new SearchByFlightDuration());//Set and use search by duration
		searchContext.printS(airline);//print flight by selected orders
		System.out.println();

		/**Observer**/
		// Create an ObservableFlight object with the flight
		ObservableFlight observableFlight = new ObservableFlight(flight1);

		// Create observers (passenger and employee)
		Passenger passengerObserver = new Passenger("Yossi");
		AirlineEmployee employeeObserver = new AirlineEmployee("Shalom");
		AirlineEmployee employeeObserver1 = new AirlineEmployee("Miniom1");
		AirlineEmployee employeeObserver2 = new AirlineEmployee("Minion2");
		AirlineEmployee employeeObserver3 = new AirlineEmployee("Minion3");

		//Add observers to the ObservableFlight
		observableFlight.addObserver(passengerObserver);
		observableFlight.addObserver(employeeObserver);
		observableFlight.addObserver(employeeObserver1);

		//Create a FlightChangeController instance
		FlightChangeController flightChangeController = new FlightChangeController(flight1, observableFlight);

		//Update the departure time and notify observers
		LocalDateTime newDepartureTime = LocalDateTime.of(2024, 4, 23, 14, 30);
		flightChangeController.updateDepartureTime(newDepartureTime);
		System.out.println("Departure time updated.\n");

		//Update the price and notify observers
		double newPrice = 200.00;
		flightChangeController.updatePrice(newPrice);
		System.out.println("Price updated.\n");

		Publisher msgMinions = new Publisher();
		msgMinions.addObserver(employeeObserver1);
		msgMinions.addObserver(employeeObserver2);
		msgMinions.addObserver(employeeObserver3);

		msgMinions.notifyObservers("You are all individuals.");
	}

}
