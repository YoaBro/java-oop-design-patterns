package aviation.unit;

import java.util.List;

public interface FlightSearchStrategy {
	//Every search type class needs to receive the list of flights and search according to their strategy
	List<Flight> searchFlights(List<AirlineComponent> flights);
	
	public void printS(List<AirlineComponent> flights);
}
