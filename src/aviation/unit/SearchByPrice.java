package aviation.unit;

import java.util.Comparator;
import java.util.List;

public class SearchByPrice implements FlightSearchStrategy {
	@Override
	public List<Flight> searchFlights(List<AirlineComponent> flights) {
        List<Flight> onlyflights = onlyFlightsFilter.filterFlights(flights);

		//Sort flights by price
		onlyflights.sort(Comparator.comparingDouble(Flight::getPrice));
		return onlyflights;//return sorted list
	}
	
	public void printS(List<AirlineComponent> flights) {
		List<Flight> onlyflights =searchFlights(flights);
		System.out.println("Flights sorted by price:");
		for (Flight flight : onlyflights) {
			System.out.println("Flight Number: " + flight.getFlightNumber() + ", Price: $" + flight.getPrice());
		}
	}
}
