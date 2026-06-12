package aviation.unit;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class onlyFlightsFilter {
	
	// Utility method to filter FlightComponent list and retrieve only flights
	public static List<Flight> filterFlights(List<AirlineComponent> components) {
		List<AirlineComponent> componentsCopy = new ArrayList<>(components);
		List<Flight> flights = new ArrayList<>();

		Iterator<AirlineComponent> iterator = componentsCopy.iterator();

		while (iterator.hasNext()) {
		    AirlineComponent component = iterator.next();

		    if (component instanceof Flight) {
		        Flight flight = (Flight) component;
		        flights.add(flight);
		    } else if (component instanceof Airline) {
		        Airline airlineComponent = (Airline) component;
		        flights.addAll(filterFlights(airlineComponent.getList()));
		    }

		    iterator.remove();  // Safely remove the current element from the iterator
		}
		
		/**for (AirlineComponent component : componentsCopy) {
			if (component instanceof Flight) {
				Flight flight = (Flight) component;
				flights.add(flight);
			}
			else if (component instanceof Airline) {
			    Airline airlineComponent = (Airline) component;
			    // Recursively filter flights from the components of the airline
			    flights.addAll(filterFlights(airlineComponent.getList()));
			}
			componentsCopy.remove(component);
		}**/

		return flights;
	}

	/**private static List<Flight> filterFlights(AirlineComponent components) {
		// Utility method to filter FlightComponent list and retrieve only flights
		List<Flight> flights = new ArrayList<>();

		for (AirlineComponent component : components) {
			if (component instanceof Flight) {
				Flight flight = (Flight) component;
				flights.add(flight);
			}
			else if (component instanceof Airline) {
				//If the component is an airline, recursively filter flights within its components
				AirlineComponent airline = (Airline) component;
				flights.addAll(filterFlights(airline));
			}
		}

		return flights;
	}**/
}
