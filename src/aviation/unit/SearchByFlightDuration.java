package aviation.unit;

import java.util.Comparator;
import java.util.List;

public class SearchByFlightDuration implements FlightSearchStrategy {
	@Override
	public List<Flight> searchFlights(List<AirlineComponent> flights) {
        List<Flight> onlyflights = onlyFlightsFilter.filterFlights(flights);

		//Sort flights by duration
		onlyflights.sort(Comparator.comparing(Flight::getDuration));
		return onlyflights;//return sorted list
	}
	
	public void printS(List<AirlineComponent> flights) {
		List<Flight> onlyflights =searchFlights(flights);
		System.out.println("Flights sorted by duration:");
		//List<AirlineComponent> sortedByPrice = searchContext.searchFlights(flights);
		for (Flight flight : onlyflights) {
			System.out.println("Flight Number: " + flight.getFlightNumber() + ", Duration: " + flight.getDuration());
		}
	}
}
